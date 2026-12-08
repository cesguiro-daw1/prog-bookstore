package es.cesguiro.bookstore.back;

import es.cesguiro.bookstore.back.controller.BookController;
import es.cesguiro.bookstore.back.domain.repository.AuthorRepository;
import es.cesguiro.bookstore.back.domain.repository.BookRepository;
import es.cesguiro.bookstore.back.domain.repository.PublisherRepository;
import es.cesguiro.bookstore.back.domain.service.BookService;
import es.cesguiro.bookstore.back.domain.service.impl.BookServiceImpl;
import es.cesguiro.bookstore.back.persistence.dao.AuthorDao;
import es.cesguiro.bookstore.back.persistence.dao.BookDao;
import es.cesguiro.bookstore.back.persistence.dao.PublisherDao;
import es.cesguiro.bookstore.back.persistence.dao.impl.AuthorDaoImpl;
import es.cesguiro.bookstore.back.persistence.dao.impl.BookDaoFile;
import es.cesguiro.bookstore.back.persistence.dao.impl.BookDaoImpl;
import es.cesguiro.bookstore.back.persistence.dao.impl.PublisherDaoImpl;
import es.cesguiro.bookstore.back.persistence.repository.impl.AuthorRepositoryImpl;
import es.cesguiro.bookstore.back.persistence.repository.impl.BookRepositoryImpl;
import es.cesguiro.bookstore.back.persistence.repository.impl.PublisherRepositoryImpl;

import java.nio.file.Path;

public class AppConfig {

    public static BeanContainer createContainer() {
        BeanContainer container = new BeanContainer();

        // Para volver a la memoria: container.register(BookDao.class, new BookDaoImpl());
        container.register(BookDao.class,
                new BookDaoFile(Path.of("books.txt"), new BookDaoImpl().findAll()));
        container.register(PublisherDao.class, new PublisherDaoImpl());
        container.register(AuthorDao.class, new AuthorDaoImpl());

        container.register(BookRepository.class,
                new BookRepositoryImpl(container.get(BookDao.class)));
        container.register(PublisherRepository.class,
                new PublisherRepositoryImpl(container.get(PublisherDao.class)));
        container.register(AuthorRepository.class,
                new AuthorRepositoryImpl(container.get(AuthorDao.class)));

        container.register(BookService.class,
                new BookServiceImpl(
                        container.get(BookRepository.class),
                        container.get(PublisherRepository.class),
                        container.get(AuthorRepository.class)));
        container.register(BookController.class,
                new BookController(container.get(BookService.class)));

        return container;
    }
}
