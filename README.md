# Todo List

![Java 25](https://img.shields.io/badge/Java-25-E76F00?logo=openjdk&logoColor=white)
![Spring Boot 4.2](https://img.shields.io/badge/Spring%20Boot-4.2.0-6DB33F?logo=springboot&logoColor=white)
![Tests 14](https://img.shields.io/badge/tests-14%20passed-brightgreen)

Веб-приложение для управления задачами (todo-список) на **Spring Boot**. REST API + простой интерфейс на чистом JavaScript без фреймворков. Pet-проект: Java-часть написана вручную как учебная работа со стеком Spring.

![Демо](docs/demo.png)

## О проекте

**Java-часть** — сущность, репозиторий, сервис, контроллер, DTO, обработка ошибок и все 14 тестов — написана вручную.

**JavaScript** в `index.html` (логика интерфейса: запросы к API и отрисовка списка) сгенерирован с помощью ИИ и не является самостоятельной разработкой.

## Технологии

| Категория | Технологии |
|---|---|
| Язык | Java 25 |
| Фреймворк | Spring Boot 4.2 (Spring Web MVC, Spring Data JPA, Validation) |
| ORM | Hibernate (JPA) |
| База данных | H2 (in-memory) + H2 Console |
| Сборка | Gradle (Kotlin DSL) |
| Утилиты | Lombok |
| Тесты | JUnit 5, Mockito, AssertJ, Spring MockMvc, `@DataJpaTest` |

## Функционал

- создание, просмотр и удаление задач;
- переключение статуса `TODO` / `DONE` чекбоксом;
- фильтрация списка по статусу;
- валидация заголовка (непустой, до 200 символов) с выводом ошибок;
- веб-интерфейс на главной странице;
- веб-консоль H2 для просмотра данных.

## API

| Метод | Путь | Описание | Ответы |
|---|---|---|---|
| `GET` | `/api/tasks?status=DONE` | список задач (фильтр опционален) | `200` |
| `GET` | `/api/tasks/{id}` | одна задача | `200`, `404` |
| `POST` | `/api/tasks` | создать задачу | `201` + `Location`, `400` |
| `PATCH` | `/api/tasks/{id}` | обновить title и/или статус | `200`, `404` |
| `DELETE` | `/api/tasks/{id}` | удалить задачу | `204`, `404` |

Пример запроса:

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Купить молоко"}'
```

## Архитектура

Слои общаются только в одну сторону: `Controller → Service → Repository → БД`.

```
com.example.todolist
├── task
│   ├── Task                 # JPA-сущность (таблица tasks)
│   ├── TaskStatus           # enum: TODO, DONE
│   ├── TaskRepository       # Spring Data JpaRepository
│   ├── TaskService          # бизнес-логика
│   ├── TaskController       # REST-эндпоинты
│   ├── dto                  # record-записи: запросы и ответы API
│   └── exception            # TaskNotFoundException + GlobalExceptionHandler
└── TodolistApplication      # точка входа
```

Решения по дизайну:

- **DTO отдельно от сущности** — внешний контракт API не зависит от структуры таблицы в БД;
- **сервисный слой** — бизнес-правила (статус по умолчанию, частичное обновление) изолированы от HTTP;
- **`@RestControllerAdvice`** — исключения превращаются в HTTP-коды в одном месте, без `try/catch` в методах;
- **Spring Data** — реализация репозитория и SQL генерируются из интерфейса, ручной JDBC не используется.

## Запуск

Требования: JDK 25.

```bash
./gradlew bootRun
```

- http://localhost:8080 — интерфейс приложения;
- http://localhost:8080/h2-console — консоль H2 (JDBC URL `jdbc:h2:mem:...` смотреть в логе запуска, пользователь `sa`, пароль пустой).

## Тесты

```bash
./gradlew test
```

**14 тестов** в трёх слоях:

| Слой | Класс | Что проверяет | Инструменты |
|---|---|---|---|
| API | `TaskApiTest` (6) | HTTP-коды, JSON, валидация, полный CRUD | `@SpringBootTest` + MockMvc |
| Логика | `TaskServiceTest` (5) | бизнес-правила, обработка «не найдено» | JUnit 5 + Mockito (юнит, без БД) |
| Данные | `TaskRepositoryTest` (2) | реальные запросы к БД | `@DataJpaTest` + H2 |

Отчёт с результатами: `build/reports/tests/test/index.html`.
