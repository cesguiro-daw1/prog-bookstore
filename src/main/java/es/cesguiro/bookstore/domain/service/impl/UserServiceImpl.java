package es.cesguiro.bookstore.domain.service.impl;

import es.cesguiro.bookstore.auth.SecurityContextHolder;
import es.cesguiro.bookstore.auth.UserPrincipal;
import es.cesguiro.bookstore.domain.exception.ResourceNotFoundException;
import es.cesguiro.bookstore.domain.model.User;
import es.cesguiro.bookstore.domain.repository.UserRepository;
import es.cesguiro.bookstore.domain.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User findCurrent() {
        // Lo ha puesto quien inició la operación: aquí, el filtro
        UserPrincipal principal = SecurityContextHolder.getPrincipal().orElseThrow();
        return userRepository.findById(principal.userId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No existe ningún usuario con el id " + principal.userId()));
    }
}
