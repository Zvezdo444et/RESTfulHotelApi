# RESTfulHotelApi

[English](README.md) | **Русский**

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-green?style=flat-square)
![Swagger](https://img.shields.io/badge/OpenAPI-springdoc-blue?style=flat-square)

REST API для учёта отелей на Spring Boot 4: список отелей, карточка по ID, поиск по параметрам, создание отеля и добавление удобств. Техническое задание, поэтому хранилище — in-memory H2, а схема базы поднимается Liquibase'ом при старте.

## Эндпоинты

Базовый путь — `/property-view`, порт — `8092` (см. `application.properties`).

| Метод | Путь | Что делает |
| :--- | :--- | :--- |
| GET | `/hotels` | Список всех отелей (краткие данные) |
| GET | `/hotels/{id}` | Отель по ID (полные данные), 404 если нет такого |
| GET | `/hotels/search` | Поиск по `name`, `brand`, `city`, `country`, `amenities` |
| POST | `/hotels` | Создать отель (`HotelCreateDto`) |
| POST | `/hotels/{id}/amenities` | Добавить список удобств существующему отелю |

Документацию OpenAPI отдаёт springdoc (Swagger UI) — адрес подскажет лог при старте.

## Запуск

```bash
git clone https://github.com/Zvezdo444et/RESTfulHotelApi.git
cd RESTfulHotelApi
mvn spring-boot:run
```

Тесты:

```bash
mvn test
```

## Стек

- Java 21 · Spring Boot 4.0.6 (webmvc, data-jpa)
- H2 (бд в памяти) + Liquibase (`db/changelog/db.changelog-master.xml`)
- springdoc-openapi 3.0.2 (Swagger UI)
- Lombok

## Структура

```text
src/main/java/zvezdo4et/restfulapp/
├── controller/     # HotelController
├── service/        # HotelService + интерфейс IHotelService
├── repository/     # HotelRepository (Spring Data JPA)
├── specification/  # HotelSpecifications — поиск по параметрам
├── entity/         # Hotel, Address (вложенный), удобства — ElementCollection
├── dto/            # HotelCreateDto, HotelShortDto, HotelFullDto
├── mapper/         # HotelMapper
└── config/         # OpenAPI config
```
