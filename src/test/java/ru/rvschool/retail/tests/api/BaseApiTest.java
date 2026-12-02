package ru.rvschool.retail.tests.api;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import ru.rvschool.retail.api.CartsClient;
import ru.rvschool.retail.api.CatalogClient;
import ru.rvschool.retail.data.Generators;
import ru.rvschool.retail.models.Product;

@Tag("api")
public abstract class BaseApiTest {

    protected final CatalogClient catalogClient = new CatalogClient();
    protected final CartsClient cartsClient = new CartsClient();

    /** Новая пустая корзина на каждый тест. */
    protected String customerId;

    @BeforeEach
    void newCart() {
        customerId = Generators.newCustomerId();
    }

    @AfterEach
    void deleteCart() {
        try {
            cartsClient.deleteCart(customerId);
        } catch (Exception ignored) {
            // стенд может быть недоступен – тест уже упал по делу
        }
    }

    /** Первый товар каталога – для тестов, которым нужен настоящий товар. */
    protected Product anyProduct() {
        return catalogClient.getProducts(1, 1).then().statusCode(200)
                .extract().jsonPath().getList("", Product.class).get(0);
    }
}
