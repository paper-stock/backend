package pl.maropce.paperstock.watchlist.internal.dto;

import java.util.Set;

public record WatchlistDTO(
        Set<String> stockSymbols
) {
}
