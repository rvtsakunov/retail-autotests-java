package ru.rvschool.retail.tests.api;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.qameta.allure.Feature;
import io.restassured.response.Response;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.rvschool.retail.data.Generators;
import ru.rvschool.retail.models.Product;

@Feature("Каталог: API")
class CatalogTest extends BaseApiTest {

    @Test
    @DisplayName("Список товаров соответствует JSON-схеме")
    void productsListMatchesSchema() {
        Response response = catalogClient.getProducts(1, 5);

        assertEquals(200, response.statusCode(), "Неверный код ответа");
        List<Product> products = response.jsonPath().getList("", Product.class);
        assertTrue(!products.isEmpty() && products.size() <= 5,
                "Ожидали от 1 до 5 товаров, получили " + products.size());
        response.then().body(matchesJsonSchemaInClasspath("schemas/products.json"));
    }

    @Test
    @DisplayName("Товар по id совпадает с товаром из списка")
    void getProductById() {
        Product expected = anyProduct();

        Response response = catalogClient.getProduct(expected.id());

        assertEquals(200, response.statusCode(), "Неверный код ответа");
        assertEquals(expected, response.as(Product.class), "Карточка товара отличается от товара в списке");
    }

    @Test
    @DisplayName("Несуществующий товар – 404")
    void unknownProductReturns404() {
        Response response = catalogClient.getProduct(Generators.unknownProductId());

        assertEquals(404, response.statusCode(), "Неверный код ответа");
    }
}
