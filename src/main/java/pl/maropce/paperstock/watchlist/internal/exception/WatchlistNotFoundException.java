package pl.maropce.paperstock.watchlist.internal.exception;

import org.springframework.http.HttpStatus;
import pl.maropce.paperstock.exception.BaseException;

import java.util.UUID;

public class WatchlistNotFoundException extends BaseException {
    public WatchlistNotFoundException(UUID appUserId) {
        super(HttpStatus.NOT_FOUND, String.format("Watchlist for user with ID %s not found!", appUserId));
    }
}
