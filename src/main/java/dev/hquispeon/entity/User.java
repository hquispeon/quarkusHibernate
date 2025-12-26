package dev.hquispeon.entity;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;

/**
 * Entidad JPA que representa un usuario.
 *
 * Importante sobre fetching:
 * - La relación con Order se define como LAZY para evitar cargar órdenes
 *   automáticamente cuando solo se necesita el usuario.
 * - Cuando realmente se necesiten las órdenes, se debe usar JOIN FETCH
 *   desde el repositorio para evitar el problema N+1.
 */
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false)
    public String name;

    @Column(nullable = false, unique = true)
    public String email;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JsonManagedReference
    public List<Order> orders;
}
