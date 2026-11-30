package pl.maropce.paperstock.watchlist.internal.exception;

import org.springframework.http.HttpStatus;
import pl.maropce.paperstock.exception.BaseException;

public class StockNotFoundException extends BaseException {
    public StockNotFoundException(String stockSymbol) {
        super(HttpStatus.NOT_FOUND, "Stock with symbol " + stockSymbol + " not found.");
    }
}
