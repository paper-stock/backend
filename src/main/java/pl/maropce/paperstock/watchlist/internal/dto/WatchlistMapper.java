package pl.maropce.paperstock.watchlist.internal.dto;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import pl.maropce.paperstock.watchlist.internal.Watchlist;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface WatchlistMapper {

    WatchlistDTO toDTO(Watchlist watchlist);
}
