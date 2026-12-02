package ru.rvschool.retail.pages;

import static com.codeborne.selenide.Selenide.$;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

public class ProductPage extends BasePage {

    private final SelenideElement title = $(".product-detail h1");
    private final SelenideElement quantity = $("#quantity");
    private final SelenideElement increase = $("button[onclick*='increase']");
    private final SelenideElement decrease = $("button[onclick*='decrease']");
    private final SelenideElement addToCart = $("#add-to-cart");

    @Step("Открыть товар {productId}")
    public ProductPage open(String productId) {
        Selenide.open("/catalog/" + productId);
        return this;
    }

    public String title() {
        return title.getText().trim();
    }

    public int quantity() {
        return Integer.parseInt(quantity.getText().trim());
    }

    @Step("Увеличить количество на {times}")
    public ProductPage increaseQuantity(int times) {
        for (int i = 0; i < times; i++) {
            increase.click();
        }
        return this;
    }

    @Step("Уменьшить количество на {times}")
    public ProductPage decreaseQuantity(int times) {
        for (int i = 0; i < times; i++) {
            decrease.click();
        }
        return this;
    }

    @Step("Добавить товар в корзину")
    public CartPage addToCart() {
        addToCart.click();
        return new CartPage();
    }
}
