package es.cesguiro.bookstore.back.persistence.repository.impl;

import es.cesguiro.bookstore.back.domain.model.Publisher;
import es.cesguiro.bookstore.back.domain.repository.PublisherRepository;
import es.cesguiro.bookstore.back.persistence.dao.PublisherDao;
import es.cesguiro.bookstore.back.persistence.repository.mapper.PublisherEntityMapper;

import java.util.Optional;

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
