package Tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.open;

public abstract class BaseTest {

    @BeforeAll
    static void setUpAll() {
        Configuration.baseUrl = "https://avito.ru";
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadStrategy = "eager";
        Configuration.browser = "chrome";
        Configuration.headless = false;
        Configuration.timeout = 10000;
        open("/");
    }

    @BeforeEach
    public void setUp() {
        Selenide.localStorage().clear();
        Selenide.sessionStorage().clear();
        Selenide.clearBrowserCookies();
        open("/");
    }

    @AfterEach
    public void setEndEach() {
        Selenide.sleep(1500);
        Selenide.localStorage().clear();
        Selenide.sessionStorage().clear();
        Selenide.clearBrowserCookies();
    }

    @AfterAll
    static void setEndAll() {
        Selenide.closeWebDriver();
    }
}
