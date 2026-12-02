package ru.rvschool.retail.tests.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.qameta.allure.Feature;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.rvschool.retail.pages.CartPage;
import ru.rvschool.retail.pages.CatalogPage;

@Feature("Корзина: UI")
class CartUiTest extends BaseUiTest {

    @Test
    @DisplayName("Товар из каталога попадает в корзину, счётчик в шапке растёт")
    void addProductFromCatalog() {
        CatalogPage catalog = new CatalogPage().open();
        assertEquals(0, catalog.cartCount(), "У нового покупателя корзина должна быть пустой");

        String name = catalog.addToCart(0);

        CartPage cart = new CartPage();
        assertEquals(List.of(name), cart.itemNames(), "В корзине не тот товар");
        assertEquals(1, cart.cartCount(), "Неверный счётчик в шапке");
    }

    @Test
    @DisplayName("Товар удаляется из корзины")
    void removeProductFromCart() {
        new CatalogPage().open().addToCart(0);
        CartPage cart = new CartPage();

        cart.removeFirst();

        assertTrue(cart.isEmpty(), "Корзина не пустая после удаления товара");
        assertEquals(0, cart.cartCount(), "Неверный счётчик в шапке");
    }
}
