package es.cesguiro.bookstore.back;

import es.cesguiro.bookstore.back.controller.BookController;
import es.cesguiro.bookstore.back.domain.service.BookService;
import es.cesguiro.bookstore.back.domain.service.impl.BookServiceImpl;
import es.cesguiro.bookstore.back.persistence.dao.BookDao;
import es.cesguiro.bookstore.back.persistence.dao.impl.BookDaoImpl;
import es.cesguiro.bookstore.back.persistence.repository.BookRepository;
import es.cesguiro.bookstore.back.persistence.repository.impl.BookRepositoryImpl;

public class AppConfig {

    public static BeanContainer createContainer() {
        BeanContainer container = new BeanContainer();

        container.register(BookDao.class, new BookDaoImpl());
        container.register(BookRepository.class,
                new BookRepositoryImpl(container.get(BookDao.class)));
        container.register(BookService.class,
                new BookServiceImpl(container.get(BookRepository.class)));
        container.register(BookController.class,
                new BookController(container.get(BookService.class)));

        return container;
    }
}
