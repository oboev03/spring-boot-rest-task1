# Задание 1. Подготовка репозитория

Учебный проект на Java со Spring Boot и Maven. В приложении есть REST-контроллер
с двумя GET-эндпоинтами разного назначения: один возвращает текст, второй — числа.

## Что реализовано

- Java 17;
- Spring Boot 3.5.16 (требование задания: 3.5.5 или выше);
- сборка через Maven, в проекте есть Maven Wrapper (`./mvnw`);
- `GET /api/text` — возвращает текст с номером студенческого билета в формате `text/plain`;
- `GET /api/numbers` — возвращает номер студенческого билета и массив чисел в формате JSON;
- в `application.yml` задано `spring.application.name: "22"` — номер студенческого билета;
- контроллер получает его через `@Value("${spring.application.name}")` и использует в обоих ответах;
- тесты для обоих эндпоинтов и проверка значения `spring.application.name`.

## Запуск

Требуется JDK 17 или новее. Скачивать Maven отдельно не нужно — используется
Maven Wrapper.

```bash
./mvnw spring-boot:run
```

Приложение откроется на `http://localhost:8080`.

Другой вариант запуска:

```bash
./mvnw clean package
java -jar target/task1-0.0.1-SNAPSHOT.jar
```

## Эндпоинты

### 1. Текстовый ответ

```bash
curl http://localhost:8080/api/text
```

Ответ (`text/plain`):

```text
Hello from Spring Boot! Student ticket: 22
```

### 2. Числовой ответ

```bash
curl http://localhost:8080/api/numbers
```

Ответ (`application/json`):

```json
{"ticket":"22","numbers":[1,2,3,4,5]}
```

## Конфигурация

Файл `src/main/resources/application.yml`:

```yaml
spring:
  application:
    # Номер студенческого билета
    name: "22"
```

## Тесты

```bash
./mvnw test
```

Проверяются:

- значение `spring.application.name` равно `22`;
- `GET /api/text` возвращает текст с номером `22` и типом `text/plain`;
- `GET /api/numbers` возвращает объект с номером `22` и массивом `[1,2,3,4,5]` с типом `application/json`.

## Структура проекта

```text
spring-boot-rest-task1/
├── .mvn/wrapper/                 настройки Maven Wrapper
├── mvnw, mvnw.cmd                скрипты запуска Maven
├── pom.xml                       конфигурация Maven
├── README.md
└── src/
    ├── main/
    │   ├── java/com/example/task1/
    │   │   ├── Task1Application.java
    │   │   └── controller/TaskController.java
    │   └── resources/application.yml
    └── test/java/com/example/task1/Task1ApplicationTests.java
```