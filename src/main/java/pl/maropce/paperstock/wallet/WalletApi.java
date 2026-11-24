package pl.maropce.paperstock.wallet;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pl.maropce.paperstock.wallet.internal.WalletService;

import java.math.BigDecimal;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class WalletApi {

    private final WalletService walletService;

    public void creditDeposit(UUID appUserId, BigDecimal amount, UUID depositId) {
        walletService.creditDeposit(appUserId, amount, depositId);;
    }

    public void creditSaleProceeds(UUID appUserId, BigDecimal amount, UUID orderId) {
        walletService.creditSaleProceeds(appUserId, amount, orderId);
    }

    public void withdraw(UUID appUserId, BigDecimal amount, UUID referenceId) {
        walletService.withdraw(appUserId, amount, referenceId);
    }

    public void reserveFunds(UUID appUserId, BigDecimal amount, UUID orderId) {
        walletService.reserveFunds(appUserId, amount, orderId);
    }

    public void releaseReservedFunds(UUID appUserId, BigDecimal amount, UUID orderId) {
        walletService.releaseReservedFunds(appUserId, amount, orderId);
    }

    public void deductReservedFunds(UUID appUserId, BigDecimal amount, UUID orderId) {
        walletService.deductReservedFunds(appUserId, amount, orderId);
    }

    public BigDecimal getWalletBalance(UUID appUserId) {
        return walletService.getWallet(appUserId).balance();
    }
}
