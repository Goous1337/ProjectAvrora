# ProjectAvrora — UI и API автотесты

Java 17, Maven, JUnit 5, Playwright, REST Assured, AssertJ, Awaitility и Allure.

## Локальный запуск

```bash
mvn clean test
```

Для UI-тестов необходим установленный браузер Chromium Playwright.

## Allure

После запуска тестов результаты сохраняются в `allure-results/`.
Сгенерировать HTML:

```bash
mvn allure:report
```

Отчёт: `target/site/allure-maven-plugin/index.html`.

## Docker

```bash
docker compose build
docker compose run --rm tests
docker compose run --rm tests mvn -B allure:report
```

Результаты Allure и Surefire сохраняются в локальные каталоги проекта.

## Настройки

- `BASE_URL` — UI URL
- `API_URL` — API URL
- `BROWSER_HEADLESS` — headless режим
- `TIMEOUT_MS` — тайм-аут Playwright в миллисекундах

Тестовые учётные записи создаются с уникальными именами и удаляются после тестов. UI использует синтетические данные, не
связанные с реальными пользователями.
