package pl.maropce.paperstock.wallet.internal.dto;

import java.math.BigDecimal;

public record WalletDTO(
        BigDecimal balance,
        BigDecimal reservedBalance
) {
}
