package dev.hquispeon.controller;

import dev.hquispeon.entity.Order;
import dev.hquispeon.service.OrderService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/users/{userId}/orders")
@Produces(MediaType.APPLICATION_JSON)
public class OrderResource {

    OrderService orderService;
    
    @Inject
    public OrderResource(OrderService orderService) {
		this.orderService = orderService;
	}

    @GET
    public List<Order> ordersByUser(@PathParam("userId") Long userId) {
        return orderService.ordersByUser(userId);
    }
}
