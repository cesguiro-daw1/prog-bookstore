package es.cesguiro.bookstore.persistence.repository.impl;

import es.cesguiro.bookstore.domain.model.Availability;
import es.cesguiro.bookstore.domain.repository.AvailabilityRepository;
import es.cesguiro.bookstore.persistence.dao.StockDao;
import es.cesguiro.bookstore.persistence.repository.mapper.StockEntityMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class AvailabilityRepositoryImpl implements AvailabilityRepository {

    private final StockDao stockDao;

    public AvailabilityRepositoryImpl(StockDao stockDao) {
        this.stockDao = stockDao;
    }

    @Override
    public Optional<Availability> findByIsbn(String isbn) {
        return stockDao.findByIsbn(isbn).map(StockEntityMapper::toDomain);
    }
}
