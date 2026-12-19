package Tests;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import com.codeborne.selenide.ClickOptions;
import static com.codeborne.selenide.Selenide.open;

@Tags({
        @Tag("Navigation"),
        @Tag("Smoke")
})
public class AvitoNavigationTest extends BaseTest {

    @Test
    @DisplayName("Проверка базового URL")
    void checkMainUrlTest() {
        webdriver().shouldHave(urlContaining("avito.ru"));
    }

    @Test
    @DisplayName("Feature-101: Временно отключённый тест")
    @Disabled("Тест отключён")
    void disabledTest() {
        $(byText("Несуществующий элемент")).shouldBe(visible);
    }

    @Tag("Categories")
    @Test
    @DisplayName("Переход в раздел Авто и проверка URL")
    void openAutoCategoryTest() {
        open("/transport");
        webdriver().shouldHave(urlContaining("/transport"));
    }

}
