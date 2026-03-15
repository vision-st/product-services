# 🧩 Product Service

![Java](https://img.shields.io/badge/Java-17+-orange) ![Spring
Boot](https://img.shields.io/badge/SpringBoot-3.x-brightgreen)
![Build](https://img.shields.io/badge/build-Maven-blue)
![Architecture](https://img.shields.io/badge/architecture-layered-blueviolet)
![License](https://img.shields.io/badge/license-MIT-lightgrey)

Microservicio desarrollado con **Spring Boot** que expone una **API REST
para la gestión de productos**.

El proyecto implementa una arquitectura por capas que separa claramente:

-   Controladores REST
-   Lógica de negocio
-   Acceso a datos
-   Modelos de persistencia
-   DTOs de entrada y salida

------------------------------------------------------------------------

# Tabla de Contenidos

-   Descripción del Proyecto
-   Arquitectura
-   Estructura del Proyecto
-   Flujo de una Petición
-   Endpoints
-   Tecnologías Utilizadas
-   Conceptos Aplicados
-   Ejecución del Proyecto
-   Mejoras Futuras

------------------------------------------------------------------------

#  Descripción del Proyecto

Este proyecto implementa un **microservicio REST para la gestión de
productos**.

Su objetivo principal es demostrar una estructura de backend limpia
utilizando **Spring Boot**, aplicando buenas prácticas como:

-   Arquitectura por capas
-   Uso de DTOs
-   Separación entre modelo de persistencia y modelo de API
-   Uso de Spring Data JPA
-   Uso de ResponseEntity para respuestas HTTP correctas

------------------------------------------------------------------------

#  Arquitectura

Controller → Service → Repository → Database

Cada capa tiene una responsabilidad clara:

  Capa         Responsabilidad
  ------------ -----------------------------
  Controller   Recibir solicitudes HTTP
  Service      Contener lógica de negocio
  Repository   Acceso a base de datos
  Entity       Representación de tablas
  DTO          Objetos de entrada y salida

------------------------------------------------------------------------

#  Estructura del Proyecto

src/main/java/com/duoc/product_service

ProductServiceApplication.java

controller/ ProductController.java

dto/ ProductRequest.java ProductResponse.java

entity/ ProductEntity.java

repository/ ProductRepository.java

service/ ProductService.java

------------------------------------------------------------------------

#  Flujo de una Petición

1.  Cliente realiza solicitud HTTP.
2.  Controller recibe la solicitud.
3.  Controller llama al Service.
4.  Service consulta al Repository.
5.  Repository consulta la base de datos.
6.  Se transforma la entidad a DTO.
7.  Se retorna la respuesta HTTP al cliente.

------------------------------------------------------------------------

#  Endpoints

## Obtener todos los productos

GET /products

Respuesta ejemplo:

\[ { "id": 1, "name": "Teclado Mecánico", "price": 45990 }\]

------------------------------------------------------------------------

## Obtener producto por ID

GET /products/{id}

Respuesta:

{ "id": 1, "name": "Teclado Mecánico", "price": 45990 }

Si no existe:

HTTP 404 Not Found

------------------------------------------------------------------------

#  Tecnologías Utilizadas

-   Java 17
-   Spring Boot
-   Spring Web
-   Spring Data JPA
-   Lombok
-   Maven

------------------------------------------------------------------------

#  Conceptos Aplicados

-   Arquitectura por capas
-   APIs REST
-   DTO Pattern
-   Repository Pattern
-   Dependency Injection
-   Manejo de respuestas HTTP
-   ORM con JPA

------------------------------------------------------------------------

#  Ejecución del Proyecto

Clonar repositorio:

git clone https://github.com/tu-repositorio/product-service.git

Ejecutar con Maven:

mvn spring-boot:run

O ejecutar la clase:

ProductServiceApplication

------------------------------------------------------------------------

#  Mejoras Futuras

-   POST /products
-   PUT /products/{id}
-   DELETE /products/{id}
-   Swagger / OpenAPI
-   Pruebas unitarias
-   Dockerización

------------------------------------------------------------------------

#  Autor

Proyecto educativo para comprender desarrollo de microservicios con
Spring Boot.
