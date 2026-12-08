package es.cesguiro.bookstore.persistence.dao.impl;

import org.springframework.stereotype.Repository;
import es.cesguiro.bookstore.persistence.dao.PublisherDao;
import es.cesguiro.bookstore.persistence.dao.entity.PublisherEntity;

import java.util.List;
import java.util.Optional;

@Repository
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
