# ProjectAvrora — UI и API автотесты

Автоматизированные UI- и API-тесты на Java 17 с использованием Maven, JUnit 5, Playwright, REST Assured, AssertJ, Awaitility и Allure.

## Технологический стек

- **Java 17** — язык проекта.
- **Maven** — сборка и управление зависимостями.
- **JUnit 5** — тестовый фреймворк.
- **Playwright** — UI-автоматизация браузера Chromium.
- **REST Assured** — API-тестирование.
- **AssertJ** — fluent-проверки.
- **Awaitility** — ожидание асинхронных условий.
- **Allure** — отчёты и вложения.
- **Docker** — воспроизводимое окружение запуска.
- **GitHub Actions** — CI для Push и Pull Request в main.

## Структура проекта

Исходный код тестов находится в `src/test/java`:

- `core/` — базовая инфраструктура UI-тестов.
- `config/` — конфигурация и тестовые данные.
- `tests/` — UI- и API-сценарии.

## Локальный запуск

Запустить весь набор тестов:

```bash
mvn clean test
```

Запустить только UI-тесты:

```bash
mvn clean test '-Dtest=*UiTest,*PageTest'
```

Запустить только API-тесты:

```bash
mvn test '-Dtest=*ApiTest'
```

Для локального запуска UI-тестов необходим браузер Chromium Playwright. Если браузер не установлен:

```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
```

## Docker

Собрать образ и выполнить весь набор тестов:

```bash
docker compose build
docker compose run --rm tests
```

Сгенерировать Allure HTML после тестов:

```bash
docker compose run --rm tests mvn -B allure:report
```

## Allure

После выполнения тестов результаты сохраняются в `allure-results/`.

HTML-отчёт генерируется командой `mvn allure:report` и находится здесь:

```
target/site/allure-maven-plugin/index.html
```

При падении UI-теста базовый класс прикладывает к Allure скриншот, URL страницы и Playwright Trace ZIP. Trace можно открыть локально командой:

```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="show-trace path/to/trace.zip"
```

## CI

GitHub Actions запускается при Push и Pull Request в ветку `main`, а также вручную.

В pipeline:
1. Собирается Docker-образ.
2. UI-тесты запускаются отдельным Maven-вызовом.
3. API-тесты запускаются отдельным Maven-вызовом.
4. Allure HTML генерируется независимо от результата тестов, если есть результаты.
5. Результаты Allure и Surefire загружаются как GitHub Actions Artifact на 14 дней.

## Конфигурация

Поддерживаются переменные окружения:

| Переменная | Назначение |
|---|---|
| `BASE_URL` | URL тестируемого UI |
| `API_URL` | URL API |
| `BROWSER_HEADLESS` | Headless-режим Chromium |
| `TIMEOUT_MS` | Тайм-аут Playwright в миллисекундах |
| `LOG_REQUESTS` | Включение логирования API-запросов |

Тестовые учётные записи используют уникальные имена. UI-сценарии используют синтетические данные, не связанные с реальными пользователями.
