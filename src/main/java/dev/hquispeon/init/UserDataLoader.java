package dev.hquispeon.init;

import dev.hquispeon.entity.Order;
import dev.hquispeon.entity.User;
import dev.hquispeon.repository.UserRepository;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@ApplicationScoped
public class UserDataLoader {

    private final UserRepository userRepository;

    public UserDataLoader(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    void onStart(@Observes StartupEvent ev) {

        IntStream.rangeClosed(1, 5).forEach(i -> {
            User user = new User();
            user.name = "User " + i;
            user.email = "user" + i + "@mail.com";

            List<Order> orders = IntStream.rangeClosed(1, 5)
                    .mapToObj(j -> {
                        Order order = new Order();
                        order.description = "Order " + j + " of User " + i;
                        order.user = user;
                        return order;
                    })
                    .collect(Collectors.toList());

            user.orders = orders;
            userRepository.persist(user);
        });
    }
}