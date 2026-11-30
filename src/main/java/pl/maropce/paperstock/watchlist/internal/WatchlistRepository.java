package pl.maropce.paperstock.watchlist.internal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface WatchlistRepository extends JpaRepository<Watchlist, UUID> {

    Optional<Watchlist> findByAppUserId(UUID appUserId);

    boolean existsByAppUserId(UUID appUserId);
}
