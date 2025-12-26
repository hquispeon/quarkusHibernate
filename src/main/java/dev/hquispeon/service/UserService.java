package dev.hquispeon.service;

import dev.hquispeon.entity.User;
import dev.hquispeon.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class UserService {

    UserRepository userRepository;
    
    @Inject
    public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

    public List<User> listUsersLazy() {
        // Solo usuarios (orders NO se cargan aquí)
        return userRepository.listAll();
    }

    public List<User> listUsersWithOrders() {
        // Usuarios + órdenes en una sola query
        return userRepository.findAllWithOrders();
    }
}
