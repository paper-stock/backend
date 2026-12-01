package pl.maropce.paperstock.stock.internal.dto;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import pl.maropce.paperstock.stock.StockDTO;
import pl.maropce.paperstock.stock.internal.Stock;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface StockMapper {

    StockDTO toDTO(Stock stock);
}
