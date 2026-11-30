package pl.maropce.paperstock.watchlist.internal;

import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import pl.maropce.paperstock.appUserDetails.AppUserDetails;
import pl.maropce.paperstock.watchlist.internal.dto.WatchlistDTO;

@RestController
@RequestMapping("/api/watchlist")
@RequiredArgsConstructor
@Validated
public class WatchlistController {

    private final WatchlistService watchlistService;

    @GetMapping
    public ResponseEntity<WatchlistDTO> getWatchlist(
            @AuthenticationPrincipal AppUserDetails appUserDetails
    ) {
        WatchlistDTO watchlist = watchlistService.getWatchlist(appUserDetails.getAppUserId());
        return ResponseEntity.ok(watchlist);
    }

    @PutMapping("/{symbol}")
    public ResponseEntity<WatchlistDTO> addToWatchlist(
            @AuthenticationPrincipal AppUserDetails appUserDetails,
            @PathVariable @Pattern(regexp = "^[A-Za-z0-9.-]{1,24}$") String symbol
    ) {
        WatchlistDTO watchlist = watchlistService.addToWatchlist(appUserDetails.getAppUserId(), symbol);
        return ResponseEntity.ok(watchlist);
    }

    @DeleteMapping("/{symbol}")
    public ResponseEntity<WatchlistDTO> removeFromWatchlist(
            @AuthenticationPrincipal AppUserDetails appUserDetails,
            @PathVariable @Pattern(regexp = "^[A-Za-z0-9.-]{1,24}$") String symbol
    ) {
        WatchlistDTO watchlist = watchlistService.removeFromWatchlist(appUserDetails.getAppUserId(), symbol);
        return ResponseEntity.ok(watchlist);
    }

}
