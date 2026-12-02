package ru.rvschool.retail.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.rvschool.retail.config.Config;
import ru.rvschool.retail.models.CartItem;

/** REST API корзины (сервис cart). Корзина привязана к customerId. */
public class CartsClient extends BaseClient {

    public CartsClient() {
        super(Config.CARTS_URL);
    }

    @Step("Получить корзину {customerId}")
    public Response getCart(String customerId) {
        return request().get("/carts/{customerId}", customerId);
    }

    @Step("Удалить корзину {customerId}")
    public Response deleteCart(String customerId) {
        return request().delete("/carts/{customerId}", customerId);
    }

    @Step("Получить товары корзины {customerId}")
    public Response getItems(String customerId) {
        return request().get("/carts/{customerId}/items", customerId);
    }

    @Step("Получить товар {itemId} из корзины {customerId}")
    public Response getItem(String customerId, String itemId) {
        return request().get("/carts/{customerId}/items/{itemId}", customerId, itemId);
    }

    @Step("Добавить товар в корзину {customerId}")
    public Response addItem(String customerId, CartItem item) {
        return request().body(item).post("/carts/{customerId}/items", customerId);
    }

    @Step("Изменить товар в корзине {customerId}")
    public Response updateItem(String customerId, CartItem item) {
        return request().body(item).patch("/carts/{customerId}/items", customerId);
    }

    @Step("Удалить товар {itemId} из корзины {customerId}")
    public Response removeItem(String customerId, String itemId) {
        return request().delete("/carts/{customerId}/items/{itemId}", customerId, itemId);
    }
}
