package ru.rvschool.retail.tests.ui;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;
import ru.rvschool.retail.config.Config;

@Tag("ui")
public abstract class BaseUiTest {

    @BeforeAll
    static void setUpBrowser() {
        Configuration.baseUrl = Config.BASE_URL;
        Configuration.browser = "chrome";
        Configuration.browserSize = "1366x900";
        Configuration.timeout = Config.PAGE_TIMEOUT_MS;
        Configuration.pageLoadTimeout = Config.PAGE_TIMEOUT_MS;
        Configuration.headless = Config.HEADLESS;
        if (!Config.SELENIUM_URL.isEmpty()) {
            Configuration.remote = Config.SELENIUM_URL;
        }
        // шаги, скриншот и HTML страницы при падении – в отчёт Allure
        SelenideLogger.addListener("allure", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /** Каждый тест – новый браузер, а значит новый покупатель с пустой корзиной. */
    @AfterEach
    void closeBrowser() {
        Selenide.closeWebDriver();
    }
}
