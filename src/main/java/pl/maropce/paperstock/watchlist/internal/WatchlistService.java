package pl.maropce.paperstock.watchlist.internal;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.maropce.paperstock.stock.StockApi;
import pl.maropce.paperstock.watchlist.internal.dto.WatchlistDTO;
import pl.maropce.paperstock.watchlist.internal.dto.WatchlistMapper;
import pl.maropce.paperstock.watchlist.internal.exception.StockNotFoundException;
import pl.maropce.paperstock.watchlist.internal.exception.WatchlistLimitExceededException;
import pl.maropce.paperstock.watchlist.internal.exception.WatchlistNotFoundException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WatchlistService {

    @Value("${watchlist.max-size:50}")
    private int maxWatchlistSize;

    private final WatchlistRepository watchlistRepository;
    private final WatchlistMapper watchlistMapper;
    private final StockApi stockApi;

    @Transactional
    public WatchlistDTO getWatchlist(UUID appUserId) {
        Watchlist watchlist = watchlistRepository.findByAppUserId(appUserId)
                .orElseThrow(() -> new WatchlistNotFoundException(appUserId));
        return watchlistMapper.toDTO(watchlist);
    }

    @Transactional
    public WatchlistDTO addToWatchlist(UUID appUserId, String stockSymbol) {
        if (!stockApi.isActiveStockExists(stockSymbol)) {
            throw new StockNotFoundException(stockSymbol);
        }

        Watchlist watchlist = watchlistRepository.findByAppUserId(appUserId)
                .orElseThrow(() -> new WatchlistNotFoundException(appUserId));

        if (!watchlist.contains(stockSymbol) && watchlist.size() >= maxWatchlistSize) {
            throw new WatchlistLimitExceededException(maxWatchlistSize);
        }
        watchlist.addStock(stockSymbol);
        Watchlist savedWatchlist = watchlistRepository.save(watchlist);
        return watchlistMapper.toDTO(savedWatchlist);
    }

    @Transactional
    public WatchlistDTO removeFromWatchlist(UUID appUserId, String symbol) {
        Watchlist watchlist = watchlistRepository.findByAppUserId(appUserId)
                .orElseThrow(() -> new WatchlistNotFoundException(appUserId));
        watchlist.removeStock(symbol);
        Watchlist savedWatchlist = watchlistRepository.save(watchlist);
        return watchlistMapper.toDTO(savedWatchlist);
    }
}
