<div align="center">

# Library Management System

**A Spring Boot demo that applies design patterns to a lending library**

![Java](https://img.shields.io/badge/Java-22-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1-6DB33F?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?logo=postgresql&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5-7952B3?logo=bootstrap&logoColor=white)

**English** · [Español](README.es.md)

</div>

## Overview

A final project for a design patterns course. It manages a catalog of books, magazines and e-books, registers members, lends copies, calculates late fees and produces reports. Email, SMS and payment providers are simulated.

> The user interface and the code are in Spanish.

## Features

- **Catalog:** books, magazines and e-books with cover image and optional PDF.
- **Maintenance:** categories, authors and periodicities, protected against deleting records in use.
- **Lending:** copy availability, loan limit per member and return with late fee.
- **Payments:** simulated checkout. A card ending in `0002` is rejected.
- **Reports:** loans by material type, overdue loans and total fees.

## Design patterns

| Type | Pattern | Where | Why |
|---|---|---|---|
| Creational | Factory Method | `patterns.factory` | A new material type is a new class, not another `switch` |
| Creational | Builder | `patterns.builder` | Isolates loan assembly and due date calculation |
| Structural | Facade | `patterns.facade` | Controllers talk to a single class |
| Structural | Decorator | `patterns.decorator` | Combines loan charges without extra subclasses |
| Structural | Adapter | `services.externos` | Swaps simulated providers without touching the rest |
| Behavioral | State | `patterns.state` | Defines the valid transitions of a copy |
| Behavioral | Observer | `patterns.observer` | Notifies several channels without coupling to them |

The project also applies GRASP and SOLID principles and documents one avoided anti-pattern, the [God Object](docs/antipatron.md).

## Getting started

Requires Java 22 and PostgreSQL. Maven is not needed: the wrapper is included.

```sql
CREATE DATABASE biblioteca_db;
```

Set your database user and password in `src/main/resources/application.properties`, then run:

```bash
./mvnw spring-boot:run       # Windows: .\mvnw.cmd spring-boot:run
```

Open `http://localhost:8081`. The schema and the initial categories, authors and periodicities are created on first start.

## Project structure

```text
src/main/java/com/biblioteca/
  domain/        JPA entities
  patterns/      Factory, Builder, State, Observer, Decorator and Facade
  services/      Business rules, external adapters and file storage
  repository/    Spring Data JPA
  controller/    Spring MVC controllers
  config/        Initial data and web configuration
```

## Documentation

In Spanish:

| Document | Content |
|---|---|
| [Database](docs/base-datos.md) | Tables, columns and relationships |
| [Configuration](docs/guia-configuracion.md) | Where to change each business rule |
| [Anti-pattern](docs/antipatron.md) | God Object, before and after |
| [Class diagram](docs/diagrama-uml.mmd) | UML in Mermaid format |

## Author

[Billy Helson Peñaran Vasquez](https://github.com/B1H3L)
