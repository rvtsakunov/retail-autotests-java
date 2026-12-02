# Автотесты учебного магазина (Java)

Шаблон проекта для модуля «Docker для тестировщика». Стек: Gradle, JUnit 5, REST Assured, Selenide, Jackson, Datafaker, Allure.

## Что внутри

```
src/test/java/ru/rvschool/retail/
  config/Config.java     адреса стенда и таймауты (переменные окружения или -Dstand.*)
  api/                   API-клиенты: каталог и корзина
  models/                модели ответов API (Jackson)
  data/Generators.java   тестовые данные (Datafaker)
  pages/                 PageObject на Selenide: каталог, товар, корзина
  tests/api/             API-тесты
  tests/ui/              UI-тесты
src/test/resources/schemas/  JSON-схемы
Dockerfile               образ с API-тестами
compose.tests.yaml       запуск тестов в контейнере рядом с магазином
```

## Запуск с компьютера

1. Поднимите магазин – стенд [retail-lab](https://github.com/rvtsakunov/retail-lab): в его папке `docker compose up -d`, дождитесь в `docker compose logs lab` строки «стенд готов».
2. Откройте проект в IntelliJ IDEA и дождитесь синхронизации Gradle.
3. Запустите тесты:

   ```bash
   ./gradlew test              # все (Windows: gradlew.bat test)
   ./gradlew test -Ptags=api   # только API
   ./gradlew test -Ptags=ui    # только UI (нужен Chrome)
   ```

4. Отчёт Allure: `./gradlew allureServe`.

Адреса по умолчанию – `http://localhost:8888` (сайт), `http://localhost:8081` (каталог), `http://localhost:8082` (корзина). Поменять можно переменными окружения `BASE_URL`, `CATALOG_URL`, `CARTS_URL`.

## Запуск в контейнере

```bash
docker compose -f compose.tests.yaml run --rm tests
```

Тесты идут в той же сети, что и магазин, поэтому адреса другие: `http://catalog:8080` вместо `http://localhost:8081`. Отчёт JUnit появится в папке `reports/` на вашем компьютере.

## Проверка

После прогона отправьте отчёт в контейнер стенда и запустите проверку:

```bash
docker cp reports retail-lab-lab-1:/check/
docker exec retail-lab-lab-1 check
```

Для итогового задания отправьте ещё и исходники – проверка посмотрит ваш код:

```bash
docker cp reports retail-lab-lab-1:/check/
docker cp src retail-lab-lab-1:/check/
docker exec retail-lab-lab-1 check
```

## Что можно дописать

В клиентах и страницах есть готовые методы, на которые ещё нет тестов:

- `CatalogClient.getTags()` – список тегов не пустой, у каждого тега есть `displayName`;
- `CatalogClient.getSize()` – размер каталога совпадает с числом товаров в списке;
- `CatalogClient.getProductsByTag()` – у всех товаров в выдаче есть нужный тег;
- `CartsClient.addItem()` дважды для одного товара – количество складывается;
- `CartsClient.deleteCart()` – после удаления корзина пустая;
- `ProductPage.increaseQuantity()` – в корзину попадает нужное количество, сумма = цена × количество;
- `CatalogPage.openTag()` – фильтр по тегу в интерфейсе.

Правила, которые проверяет авторевью:

- запросы – только через API-клиенты из `api/`, не через `given()` в тесте;
- локаторы – только в PageObject из `pages/`, не `$(...)` в тесте;
- никаких `Thread.sleep` – Selenide ждёт сам;
- в каждом тесте есть проверка;
- адреса стенда – из настроек, не строкой в тесте.
