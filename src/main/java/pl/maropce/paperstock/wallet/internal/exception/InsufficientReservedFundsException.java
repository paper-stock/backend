package pl.maropce.paperstock.wallet.internal.exception;

import org.springframework.http.HttpStatus;
import pl.maropce.paperstock.exception.BaseException;

import java.math.BigDecimal;

public class InsufficientReservedFundsException extends BaseException {
    public InsufficientReservedFundsException(BigDecimal amount, BigDecimal reservedBalance) {
        super(HttpStatus.UNPROCESSABLE_CONTENT, "Insufficient reserved funds: %s requested, but only %s available."
                .formatted(amount, reservedBalance));
    }
}
