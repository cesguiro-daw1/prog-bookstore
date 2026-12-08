package es.cesguiro.bookstore.persistence.repository.impl;

import org.springframework.stereotype.Repository;
import es.cesguiro.bookstore.domain.model.Publisher;
import es.cesguiro.bookstore.domain.repository.PublisherRepository;
import es.cesguiro.bookstore.persistence.dao.PublisherDao;
import es.cesguiro.bookstore.persistence.repository.mapper.PublisherEntityMapper;

import java.util.Optional;

@Repository
public class PublisherRepositoryImpl implements PublisherRepository {

    private final PublisherDao publisherDao;

    public PublisherRepositoryImpl(PublisherDao publisherDao) {
        this.publisherDao = publisherDao;
    }

    @Override
    public Optional<Publisher> findById(long id) {
        return publisherDao.findById(id).map(PublisherEntityMapper::toDomain);
    }
}
