# 📦 Spring Boot JPA – Fetching, Lazy/Eager y Problema N+1

Este proyecto es un **ejemplo didáctico en Spring Boot + JPA (Hibernate)** para comprender:

- Cómo funcionan las relaciones `@OneToMany`
- La diferencia entre **LAZY** y **EAGER fetching**
- El **problema N+1**
- Cómo resolverlo usando **JOIN FETCH**
- Cómo serializar correctamente entidades a **JSON**

# Quarkus Users
Proyecto de ejemplo usando Quarkus 3.x, Hibernate ORM y Panache.

## Características
- Java 21
- RESTEasy Reactive
- Hibernate ORM + Panache
- H2 en memoria
- Paginación
- OpenAPI / Swagger

## Arquitectura
entity → repository → service → resource

## Ejecución
mvn quarkus:dev

## 🧱 Modelo de Dominio

### Usuario (`User`)
- Un usuario puede tener **muchas órdenes**
- La relación está configurada como **LAZY** para evitar cargas innecesarias

## java
@OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
public List<Order> orders;

## ⚠️ Problema N+1 (Concepto Clave)
¿Qué es?

Cuando:

Se consulta una lista de usuarios

Por cada usuario se hace otra consulta adicional para traer sus órdenes

Resultado:

1 query para usuarios

N queries para órdenes

Total = N + 1 queries

Esto impacta gravemente el rendimiento.

## 🧪 Datos de Prueba

Al iniciar la aplicación se cargan:

✅ 5 usuarios

✅ Cada usuario tiene 5 órdenes

Total: 25 órdenes

Esto permite observar claramente el efecto del fetching.

## 🧪 Ejemplos de CURL

🚫 Caso N+1 (LAZY)

Problema de serialización por relación bidireccional

curl http://localhost:8080/users

📉 Verás:

1 query para users

+5 queries adicionales cuando se accede a orders

✅ Caso optimizado (JOIN FETCH)

curl http://localhost:8080/users/with-orders


📈 Verás:

1 sola query

Usuarios + órdenes juntos

📦 Consultar órdenes por usuario

curl http://localhost:8080/users/1/orders
