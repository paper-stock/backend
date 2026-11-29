package pl.maropce.paperstock.wallet.internal.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record WalletHistoryDTO(
        UUID id,
        String type,
        BigDecimal amount,
        Instant createdAt
) {
}
