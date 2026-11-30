package pl.maropce.paperstock.watchlist.internal;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static lombok.AccessLevel.PROTECTED;

@Entity
@Getter
@NoArgsConstructor(access = PROTECTED)
public class Watchlist {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true)
    private UUID appUserId;

    @ElementCollection
    private Set<String> stockSymbols;

    public static Watchlist create(UUID appUserId) {
        Watchlist watchlist = new Watchlist();
        watchlist.appUserId = appUserId;
        watchlist.stockSymbols = new HashSet<>();
        return watchlist;
    }

    public void addStock(String stockSymbol) {
        stockSymbols.add(stockSymbol);
    }

    public void removeStock(String symbol) {
        stockSymbols.remove(symbol);
    }

    public int size() {
        return stockSymbols.size();
    }

    public boolean contains(String stockSymbol) {
        return stockSymbols.contains(stockSymbol);
    }
}
