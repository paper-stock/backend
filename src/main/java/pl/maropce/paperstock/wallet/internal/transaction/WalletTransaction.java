package pl.maropce.paperstock.wallet.internal.transaction;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"type", "referenceId"}))
@Builder(access = lombok.AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class WalletTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID walletId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TransactionType type;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balanceAfter;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal reservedBalanceAfter;

    @Column(nullable = false)
    private UUID referenceId;

    @Column(nullable = false)
    private Instant createdAt;

    public static WalletTransaction create(UUID walletId, TransactionType type, BigDecimal amount, BigDecimal balanceAfter, BigDecimal reservedBalanceAfter, UUID referenceId) {
        return WalletTransaction.builder()
                .walletId(walletId)
                .type(type)
                .amount(amount)
                .balanceAfter(balanceAfter)
                .reservedBalanceAfter(reservedBalanceAfter)
                .referenceId(referenceId)
                .createdAt(Instant.now())
                .build();
    }
}
