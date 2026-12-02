package ru.rvschool.retail.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.rvschool.retail.config.Config;

/** REST API каталога товаров (сервис catalog). */
public class CatalogClient extends BaseClient {

    public CatalogClient() {
        super(Config.CATALOG_URL);
    }

    @Step("Получить список товаров: страница {page}, по {size}")
    public Response getProducts(int page, int size) {
        return request().queryParam("page", page).queryParam("size", size).get("/catalog/products");
    }

    @Step("Получить товары с тегом {tag}")
    public Response getProductsByTag(String tag) {
        return request().queryParam("tags", tag).get("/catalog/products");
    }

    @Step("Получить товар {productId}")
    public Response getProduct(String productId) {
        return request().get("/catalog/products/{id}", productId);
    }

    @Step("Получить список тегов")
    public Response getTags() {
        return request().get("/catalog/tags");
    }

    @Step("Получить количество товаров")
    public Response getSize() {
        return request().get("/catalog/size");
    }
}
