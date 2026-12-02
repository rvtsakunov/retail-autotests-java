package ru.rvschool.retail.tests.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.qameta.allure.Feature;
import io.restassured.response.Response;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ru.rvschool.retail.data.Generators;
import ru.rvschool.retail.models.Cart;
import ru.rvschool.retail.models.CartItem;

@Feature("Корзина: API")
class CartTest extends BaseApiTest {

    @Test
    @DisplayName("Товар добавляется в корзину")
    void addItemToCart() {
        CartItem item = Generators.randomCartItem();

        Response response = cartsClient.addItem(customerId, item);

        assertEquals(201, response.statusCode(), "Неверный код ответа");
        Cart cart = cartsClient.getCart(customerId).as(Cart.class);
        assertEquals(List.of(item), cart.items(), "Содержимое корзины не совпадает");
    }

    @ParameterizedTest(name = "Количество товара меняется [{0} шт.]")
    @ValueSource(ints = {2, 5, 10})
    void itemQuantityIsSaved(int quantity) {
        CartItem item = Generators.randomCartItem();
        cartsClient.addItem(customerId, item);

        Response update = cartsClient.updateItem(customerId, item.withQuantity(quantity));
        assertEquals(202, update.statusCode(), "Неверный код ответа на изменение количества");
        Response response = cartsClient.getItem(customerId, item.itemId());

        assertEquals(200, response.statusCode(), "Неверный код ответа");
        assertEquals(quantity, response.as(CartItem.class).quantity(), "Сохранилось другое количество");
    }

    @Test
    @DisplayName("Товар удаляется из корзины")
    void removeItemFromCart() {
        CartItem item = Generators.randomCartItem();
        cartsClient.addItem(customerId, item);

        Response response = cartsClient.removeItem(customerId, item.itemId());

        assertEquals(202, response.statusCode(), "Неверный код ответа");
        List<CartItem> items = cartsClient.getItems(customerId).jsonPath().getList("", CartItem.class);
        assertTrue(items.isEmpty(), "После удаления в корзине осталось: " + items);
    }
}
