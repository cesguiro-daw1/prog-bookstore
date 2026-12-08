package es.cesguiro.bookstore.back.persistence.dao.impl;

import es.cesguiro.bookstore.back.persistence.dao.PublisherDao;
import es.cesguiro.bookstore.back.persistence.dao.entity.PublisherEntity;

import java.util.List;
import java.util.Optional;

public class PublisherDaoImpl implements PublisherDao {

    private final List<PublisherEntity> publishers = List.of(
            SampleData.MINOTAURO, SampleData.DEBOLSILLO);

    @Override
    public Optional<PublisherEntity> findById(long id) {
        return publishers.stream()
                .filter(publisher -> publisher.id() == id)
                .findFirst();
    }
}
