# Curso API – Spring Boot con JPA y Arquitectura Limpia

Proyecto académico desarrollado en **Java** utilizando **Spring Boot**, **JPA (Hibernate)** y **Lombok**, aplicando principios de **Arquitectura Limpia** y **Domain-Driven Design (DDD)**.

Este repositorio corresponde al **primer avance** de la asignatura **Desarrollo de Software I**.

---

## 🎯 Objetivo del proyecto

Desarrollar una API estructurada bajo buenas prácticas de ingeniería de software, aplicando separación de responsabilidades, persistencia con JPA y conexión a una base de datos PostgreSQL.

---

## 🧩 Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Data JPA (Hibernate)
- Lombok
- PostgreSQL
- Maven

---

## 🏗️ Arquitectura aplicada

El proyecto está organizado siguiendo una **Arquitectura Limpia basada en DDD**, separando claramente las responsabilidades de cada capa:

- **Dominio**: entidades del negocio  
- **Aplicación**: casos de uso  
- **Infraestructura**: persistencia y repositorios  
- **Presentación**: controladores, DTOs y mapeadores  

Esta arquitectura permite bajo acoplamiento, alta cohesión y facilidad de mantenimiento.

---

## 📁 Estructura del proyecto

```text
src/main/java
└── com.uisrael.cursoapi
    ├── dominio
    │   └── entidades
    ├── aplicacion
    │   └── casosuso
    ├── infraestructura
    │   ├── persistencia
    │   │   └── jpa
    │   └── repositorios
    └── presentacion
        ├── controladores
        ├── dto
        └── mapeadores
```

## 💾 Persistencia y base de datos

La aplicación utiliza PostgreSQL como sistema de gestión de base de datos.

La configuración se encuentra en el archivo:
- `src/main/resources/application.properties`

- Hibernate se encarga de crear automáticamente las tablas a partir de las entidades definidas al iniciar la aplicación.