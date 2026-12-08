package es.cesguiro.bookstore.persistence.dao.impl;

import org.springframework.stereotype.Repository;
import es.cesguiro.bookstore.persistence.dao.AuthorDao;
import es.cesguiro.bookstore.persistence.dao.entity.AuthorEntity;

import java.util.List;
import java.util.Optional;

@Repository
public class AuthorDaoImpl implements AuthorDao {

    private final List<AuthorEntity> authors = List.of(
            SampleData.TOLKIEN, SampleData.PRATCHETT,
            SampleData.GAIMAN, SampleData.LE_GUIN);

    @Override
    public Optional<AuthorEntity> findById(long id) {
        return authors.stream()
                .filter(author -> author.id() == id)
                .findFirst();
    }
}
