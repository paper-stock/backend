package pl.maropce.paperstock.watchlist.internal;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;
import pl.maropce.paperstock.auth.UserRegisteredEvent;

@Component
@RequiredArgsConstructor
@Slf4j
public class WatchlistEventListener {

    private final WatchlistRepository watchlistRepository;

    @ApplicationModuleListener
    public void on(UserRegisteredEvent event) {
        if (watchlistRepository.existsByAppUserId(event.appUserId())) {
            log.debug("Watchlist already exists for user with ID: {}", event.appUserId());
            return;
        }
        
        Watchlist watchlist = Watchlist.create(event.appUserId());
        watchlistRepository.save(watchlist);
        log.debug("Created watchlist for user with ID: {}", event.appUserId());
    }
}
