package dev.hquispeon.service;

import dev.hquispeon.entity.Order;
import dev.hquispeon.repository.OrderRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class OrderService {

    OrderRepository orderRepository;
    
    @Inject
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> ordersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }
}
