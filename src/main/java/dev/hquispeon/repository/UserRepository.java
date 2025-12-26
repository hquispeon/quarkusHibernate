package dev.hquispeon.repository;

import dev.hquispeon.entity.User;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

/**
 * Repositorio de acceso a datos para User.
 *
 * Usa Panache + JPQL (HQL) para demostrar:
 * - Fetch LAZY (problema N+1)
 * - JOIN FETCH (solución)
 */
@ApplicationScoped
public class UserRepository implements PanacheRepository<User> {

    @PersistenceContext
    EntityManager em;

    /**
     * Carga usuarios SIN órdenes (LAZY).
     * Puede provocar N+1 si se accede a user.orders luego.
     */
    public List<User> findAllUsersLazy() {
        return em.createQuery(
                "SELECT u FROM User u",
                User.class
        ).getResultList();
    }

    /**
     * Carga usuarios + órdenes en una sola consulta.
     * Evita el problema N+1.
     */
    public List<User> findAllWithOrders() {
        return em.createQuery(
                "SELECT DISTINCT u FROM User u LEFT JOIN FETCH u.orders",
                User.class
        ).getResultList();
    }

    /**
     * Obtiene un usuario con sus órdenes.
     */
    public User findByIdWithOrders(Long userId) {
        return em.createQuery(
                "SELECT u FROM User u LEFT JOIN FETCH u.orders WHERE u.id = :id",
                User.class
        )
        .setParameter("id", userId)
        .getSingleResult();
    }
}
