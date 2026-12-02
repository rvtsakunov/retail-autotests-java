package ru.rvschool.retail.pages;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Selenide.$$;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import java.util.List;

public class CatalogPage extends BasePage {

    private final ElementsCollection productCards = $$(".product-card");
    private final ElementsCollection productNames = $$(".product-name");

    @Step("Открыть каталог")
    public CatalogPage open() {
        Selenide.open("/catalog");
        return this;
    }

    @Step("Открыть каталог с тегом {tag}")
    public CatalogPage openTag(String tag) {
        Selenide.open("/catalog?page=1&tag=" + tag);
        return this;
    }

    public List<String> productNames() {
        return productNames.shouldHave(sizeGreaterThan(0)).texts();
    }

    /** Добавляет в корзину товар с номером index и возвращает его название. */
    @Step("Добавить в корзину товар №{index} из каталога")
    public String addToCart(int index) {
        SelenideElement card = productCards.shouldHave(sizeGreaterThan(index)).get(index);
        String name = card.$(".product-name").getText().trim();
        card.$("button.add-to-cart").click();
        // после добавления магазин сам переходит в корзину
        return name;
    }
}
