package ru.rvschool.retail.pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

import com.codeborne.selenide.SelenideElement;

/** Общее для всех страниц магазина: шапка сайта. */
public abstract class BasePage {

    private final SelenideElement headerCartCount = $("#go-cart span");
    private final SelenideElement menuCatalog = $("#menu-catalog");

    /** Счётчик товаров на значке корзины в шапке. */
    public int cartCount() {
        return Integer.parseInt(headerCartCount.shouldBe(visible).getText().trim());
    }

    public CatalogPage goToCatalog() {
        menuCatalog.click();
        return new CatalogPage();
    }
}
