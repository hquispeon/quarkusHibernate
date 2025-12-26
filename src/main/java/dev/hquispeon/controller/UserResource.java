package dev.hquispeon.controller;

import dev.hquispeon.entity.User;
import dev.hquispeon.service.UserService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {

    UserService userService;
    
    @Inject
    public UserResource(UserService userService) {
        this.userService = userService;
    }

    /**
     * Endpoint con fetching LAZY (provoca N+1 si accedes a orders)
     */
    @GET
    public List<User> listUsersLazy() {
        return userService.listUsersLazy();
    }

    /**
     * Endpoint optimizado con JOIN FETCH
     */
    @GET
    @Path("/with-orders")
    public List<User> listUsersWithOrders() {
        return userService.listUsersWithOrders();
    }
}
