package es.cesguiro.bookstore.domain.service;

import es.cesguiro.bookstore.domain.model.User;

public interface UserService {

    // El usuario que ha iniciado la operación
    User findCurrent();
}
