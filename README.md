# RESTfulHotelApi

**English** | [Русский](README.ru.md)

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-green?style=flat-square)
![Swagger](https://img.shields.io/badge/OpenAPI-springdoc-blue?style=flat-square)

A REST API for hotel records on Spring Boot 4: list of hotels, a hotel by ID, search by parameters, creating a hotel and adding amenities. This is a technical task, so storage is an in-memory H2 and the database schema is applied by Liquibase on startup.

## Endpoints

Base path is `/property-view`, port is `8092` (see `application.properties`).

| Method | Path | Description |
| :--- | :--- | :--- |
| GET | `/hotels` | List all hotels (short data) |
| GET | `/hotels/{id}` | Hotel by ID (full data), 404 if there is no such hotel |
| GET | `/hotels/search` | Search by `name`, `brand`, `city`, `country`, `amenities` |
| POST | `/hotels` | Create a hotel (`HotelCreateDto`) |
| POST | `/hotels/{id}/amenities` | Add a list of amenities to an existing hotel |

The OpenAPI docs are served by springdoc (Swagger UI) — the startup log prints the address.

## Running

```bash
git clone https://github.com/Zvezdo444et/RESTfulHotelApi.git
cd RESTfulHotelApi
mvn spring-boot:run
```

Tests:

```bash
mvn test
```

## Stack

- Java 21 · Spring Boot 4.0.6 (webmvc, data-jpa)
- H2 (in-memory database) + Liquibase (`db/changelog/db.changelog-master.xml`)
- springdoc-openapi 3.0.2 (Swagger UI)
- Lombok

## Structure

```text
src/main/java/zvezdo4et/restfulapp/
├── controller/     # HotelController
├── service/        # HotelService + IHotelService interface
├── repository/     # HotelRepository (Spring Data JPA)
├── specification/  # HotelSpecifications — search by parameters
├── entity/         # Hotel, Address (embedded), amenities as ElementCollection
├── dto/            # HotelCreateDto, HotelShortDto, HotelFullDto
├── mapper/         # HotelMapper
└── config/         # OpenAPI config
```
