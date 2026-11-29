package pl.maropce.paperstock.wallet.internal;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.maropce.paperstock.wallet.internal.dto.WalletBalanceDTO;
import pl.maropce.paperstock.wallet.internal.dto.WalletHistoryDTO;
import pl.maropce.paperstock.wallet.internal.dto.WalletMapper;
import pl.maropce.paperstock.wallet.internal.exception.WalletNotFoundException;
import pl.maropce.paperstock.wallet.internal.transaction.TransactionType;
import pl.maropce.paperstock.wallet.internal.transaction.WalletTransaction;
import pl.maropce.paperstock.wallet.internal.transaction.WalletTransactionRepository;


import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.function.BiConsumer;

@Service
@RequiredArgsConstructor
@Slf4j
public class WalletService {

    private final WalletRepository walletRepository;
    private final WalletMapper walletMapper;
    private final WalletTransactionRepository walletTransactionRepository;

    @Transactional
    public void createWallet(UUID appUserId) {
        if (walletRepository.existsByAppUserId(appUserId)) {
            log.warn("Wallet already exists for userId={}", appUserId);
            return;
        }

        log.debug("Creating wallet for userId={}", appUserId);

        Wallet wallet = Wallet.create(appUserId);

        walletRepository.save(wallet);
    }

    @Transactional(readOnly = true)
    public WalletBalanceDTO getWalletBalance(UUID appUserId) {
        Wallet wallet = walletRepository.findByAppUserId(appUserId)
                .orElseThrow(() -> new WalletNotFoundException(appUserId));

        return walletMapper.toWalletBalanceDTO(wallet);
    }

    @Transactional
    public void creditDeposit(UUID appUserId, BigDecimal amount, UUID referenceId) {
        apply(appUserId, TransactionType.DEPOSIT, amount, referenceId, Wallet::deposit);
    }

    @Transactional
    public void creditSaleProceeds(UUID appUserId, BigDecimal amount, UUID orderId) {
        apply(appUserId, TransactionType.ORDER_SELL, amount, orderId, Wallet::deposit);
    }

    @Transactional
    public void withdraw(UUID appUserId, BigDecimal amount, UUID referenceId) {
        apply(appUserId, TransactionType.WITHDRAWAL, amount, referenceId, Wallet::withdraw);
    }

    @Transactional
    public void reserveFunds(UUID appUserId, BigDecimal amount, UUID referenceId) {
        apply(appUserId, TransactionType.ORDER_RESERVE, amount, referenceId, Wallet::reserve);
    }

    @Transactional
    public void releaseReservedFunds(UUID appUserId, BigDecimal amount, UUID referenceId) {
        apply(appUserId, TransactionType.ORDER_RELEASE_RESERVED, amount, referenceId, Wallet::releaseReserved);
    }

    @Transactional
    public void deductReservedFunds(UUID appUserId, BigDecimal amount, UUID referenceId) {
        apply(appUserId, TransactionType.ORDER_DEDUCT_RESERVED, amount, referenceId, Wallet::deductReserved);
    }

    private void apply(UUID appUserId,
                       TransactionType type,
                       BigDecimal amount,
                       UUID referenceId,
                       BiConsumer<Wallet, BigDecimal> change) {

        Wallet wallet = walletRepository.findWithLockByAppUserId(appUserId)
                .orElseThrow(() -> new WalletNotFoundException(appUserId));

        if (walletTransactionRepository.existsByTypeAndReferenceId(type, referenceId)) {
            log.warn("Wallet operation already applied, skipping: type={}, referenceId={}", type, referenceId);
            return;
        }

        change.accept(wallet, amount);

        walletTransactionRepository.save(WalletTransaction.create(
                wallet.getId(), type, amount,
                wallet.getBalance(), wallet.getReservedBalance(), referenceId));

        log.info("Wallet operation applied: type={}, userId={}, amount={}, referenceId={}",
                type, appUserId, amount, referenceId);


    }

    public List<WalletHistoryDTO> getWalletHistory(UUID appUserId) {
        Wallet wallet = walletRepository.findByAppUserId(appUserId)
                .orElseThrow(() -> new WalletNotFoundException(appUserId));

        List<WalletTransaction> depositAndWithdrawals = walletTransactionRepository.findDepositAndWithdrawals(wallet.getId());

        return depositAndWithdrawals.stream()
                .map(walletMapper::toWalletHistoryDTO)
                .toList();

    }
}
