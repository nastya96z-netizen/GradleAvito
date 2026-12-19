package Tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

@Tag("Search")
public class AvitoSearchTest extends BaseTest {

    @ParameterizedTest(name = "Поиск товара: {0}")
    @ValueSource(strings = {"Ноутбук", "Велосипед", "Электрогенератор"})
    @DisplayName("Проверка поиска по ключевым словам")
    void searchItemsTest(String searchQuery) {
        $("[data-marker='search-form/suggest/input']")
                .shouldBe(visible)
                .setValue(searchQuery)
                .pressEnter();
        webdriver().shouldHave(urlContaining("avito.ru/"));
    }
}
