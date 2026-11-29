package pl.maropce.paperstock.wallet.internal.dto;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import pl.maropce.paperstock.wallet.internal.Wallet;
import pl.maropce.paperstock.wallet.internal.transaction.WalletTransaction;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface WalletMapper {

    WalletBalanceDTO toWalletBalanceDTO(Wallet wallet);

    WalletHistoryDTO toWalletHistoryDTO(WalletTransaction walletTransaction);
}
