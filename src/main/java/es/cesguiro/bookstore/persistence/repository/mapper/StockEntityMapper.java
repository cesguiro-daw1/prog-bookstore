package es.cesguiro.bookstore.persistence.repository.mapper;

import es.cesguiro.bookstore.domain.model.Availability;
import es.cesguiro.bookstore.persistence.dao.entity.StockEntity;

public class StockEntityMapper {

    public static Availability toDomain(StockEntity stock) {
        return new Availability(stock.units(), stock.deliveryDays());
    }
}
