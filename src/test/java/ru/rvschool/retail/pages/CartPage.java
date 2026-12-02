package ru.rvschool.retail.pages;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import java.util.List;

public class CartPage extends BasePage {

    private static final String EMPTY_TEXT = "You don't have any items!";

    private final SelenideElement basket = $("#basket");
    private final ElementsCollection items = $$(".cart-item");
    private final ElementsCollection itemNames = $$(".item-name");
    // класс item-quantity в шаблоне стоит на th:block и в HTML не попадает – берём абзац с количеством
    private final ElementsCollection itemQuantities = $$(".item-name + p");
    private final SelenideElement subtotal = $(".cart-subtotal");

    public List<String> itemNames() {
        basket.shouldBe(visible);
        return itemNames.texts();
    }

    public List<Integer> itemQuantities() {
        basket.shouldBe(visible);
        return itemQuantities.texts().stream()
                .map(text -> Integer.parseInt(text.replaceAll("\\D", "")))
                .toList();
    }

    public double subtotal() {
        return Double.parseDouble(subtotal.getText().replaceAll("[^\\d.]", ""));
    }

    public boolean isEmpty() {
        return basket.shouldBe(visible).getText().contains(EMPTY_TEXT);
    }

    @Step("Удалить первый товар из корзины")
    public CartPage removeFirst() {
        int before = items.shouldHave(sizeGreaterThan(0)).size();
        items.first().$(".remove-item").click();
        items.shouldHave(size(before - 1)); // ждём, пока страница перезагрузится
        return this;
    }
}
