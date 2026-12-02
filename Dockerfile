# Образ с API-автотестами. Сборка и запуск – через compose.tests.yaml:
#   docker compose -f compose.tests.yaml run --rm tests
FROM gradle:8.11.1-jdk17

WORKDIR /app

# Сначала только описание сборки: зависимости скачаются один раз и попадут в кэш слоя
COPY settings.gradle build.gradle ./
RUN gradle --no-daemon -q dependencies --configuration testRuntimeClasspath > /dev/null

COPY src ./src

# В контейнере нет браузера – запускаем только API-тесты
CMD ["gradle", "--no-daemon", "test", "-Ptags=api"]
