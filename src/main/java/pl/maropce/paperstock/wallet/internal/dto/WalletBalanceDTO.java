package pl.maropce.paperstock.wallet.internal.dto;

import java.math.BigDecimal;

public record WalletBalanceDTO(
        BigDecimal balance,
        BigDecimal reservedBalance
) {
}
