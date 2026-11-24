package pl.maropce.paperstock.wallet.internal;

import jakarta.persistence.*;
import lombok.*;
import pl.maropce.paperstock.wallet.internal.exception.InsufficientFundsException;
import pl.maropce.paperstock.wallet.internal.exception.InsufficientReservedFundsException;
import pl.maropce.paperstock.wallet.internal.exception.InvalidAmountException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;

@Entity
@Getter
@Builder(access = lombok.AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public class Wallet {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private UUID appUserId;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal reservedBalance;

    public static Wallet create(UUID appUserId) {
        return Wallet.builder()
                .appUserId(appUserId)
                .balance(BigDecimal.ZERO)
                .reservedBalance(BigDecimal.ZERO)
                .build();
    }

    public void reserve(BigDecimal amount) {
        amount = requireValidMoney(amount);

        if (amount.compareTo(this.balance) > 0) {
            throw new InsufficientFundsException(amount, this.balance);
        }

        this.balance = this.balance.subtract(amount);
        this.reservedBalance = this.reservedBalance.add(amount);
    }

    public void releaseReserved(BigDecimal amount) {
        amount = requireValidMoney(amount);

        if (amount.compareTo(this.reservedBalance) > 0) {
            throw new InsufficientReservedFundsException(amount, this.reservedBalance);
        }

        this.reservedBalance = this.reservedBalance.subtract(amount);
        this.balance = this.balance.add(amount);
    }

    public void deductReserved(BigDecimal amount) {
        amount = requireValidMoney(amount);

        if (amount.compareTo(this.reservedBalance) > 0) {
            throw new InsufficientReservedFundsException(amount, this.reservedBalance);
        }

        this.reservedBalance = this.reservedBalance.subtract(amount);
    }

    public void deposit(BigDecimal amount) {

        amount = requireValidMoney(amount);

        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {

        amount = requireValidMoney(amount);

        if (amount.compareTo(this.balance) > 0) {
            throw new InsufficientFundsException(amount, this.balance);
        }

        this.balance = this.balance.subtract(amount);
    }

    private static BigDecimal requireValidMoney(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0
                || amount.stripTrailingZeros().scale() > 2) {
            throw new InvalidAmountException(amount);
        }
        return amount.setScale(2, RoundingMode.UNNECESSARY);
    }
}
