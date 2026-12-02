package ru.rvschool.retail.api;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import ru.rvschool.retail.config.Config;

/** Общая часть API-клиентов: адрес, таймауты, запрос и ответ в отчёте Allure. */
public abstract class BaseClient {

    protected final RequestSpecification spec;

    protected BaseClient(String baseUrl) {
        RestAssuredConfig config = RestAssured.config().httpClient(HttpClientConfig.httpClientConfig()
                .setParam("http.connection.timeout", Config.API_TIMEOUT_MS)
                .setParam("http.socket.timeout", Config.API_TIMEOUT_MS));
        this.spec = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .setConfig(config)
                .addFilter(new AllureRestAssured())
                .build();
    }

    protected RequestSpecification request() {
        return RestAssured.given().spec(spec);
    }
}
