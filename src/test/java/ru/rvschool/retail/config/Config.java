package ru.rvschool.retail.config;

/**
 * Настройки стенда. Порядок: системное свойство (-Dstand.baseUrl=...) → переменная окружения
 * (BASE_URL) → значение по умолчанию для запуска с компьютера.
 */
public final class Config {

    public static final String BASE_URL = get("stand.baseUrl", "BASE_URL", "http://localhost:8888");
    public static final String CATALOG_URL = get("stand.catalogUrl", "CATALOG_URL", "http://localhost:8081");
    public static final String CARTS_URL = get("stand.cartsUrl", "CARTS_URL", "http://localhost:8082");

    /** Сколько миллисекунд ждать ответа API и загрузки страницы. */
    public static final int API_TIMEOUT_MS = Integer.parseInt(get("stand.apiTimeoutMs", "API_TIMEOUT_MS", "2000"));
    public static final int PAGE_TIMEOUT_MS = Integer.parseInt(get("stand.pageTimeoutMs", "PAGE_TIMEOUT_MS", "6000"));

    public static final boolean HEADLESS = Boolean.parseBoolean(get("stand.headless", "HEADLESS", "false"));
    /** Адрес Selenium Grid; пусто – локальный Chrome. */
    public static final String SELENIUM_URL = get("stand.seleniumUrl", "SELENIUM_URL", "");

    private Config() {
    }

    private static String get(String property, String env, String defaultValue) {
        String value = System.getProperty(property);
        if (value == null || value.isBlank()) {
            value = System.getenv(env);
        }
        return value == null || value.isBlank() ? defaultValue : value.replaceAll("/+$", "");
    }
}
