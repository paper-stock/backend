package pl.maropce.paperstock.watchlist.internal.exception;

import org.springframework.http.HttpStatus;
import pl.maropce.paperstock.exception.BaseException;

public class WatchlistLimitExceededException extends BaseException {
    public WatchlistLimitExceededException(int maxSize) {
        super(HttpStatus.CONFLICT, "Watchlist cannot contain more than " + maxSize + " stocks.");
    }
}
