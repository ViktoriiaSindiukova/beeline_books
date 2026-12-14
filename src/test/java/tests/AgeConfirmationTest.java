package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static io.qameta.allure.Allure.step;

@DisplayName("Проверка возрастного ограничения")
public class AgeConfirmationTest extends BaseTest {

    @Test
    @DisplayName("При выборе возраста менее 18 лет отображается adultMask")
    void shouldHaveAdultMask() {
         step("Открываем главную страницу", () -> open("/"));

         step("Выбираем возраст менее 18 лет", () ->
                 ageConfirmationPage.getAgeConformationButton()
                         .shouldBe(visible).click()
         );

        step("Проверяем наличие adultMask на странице", () ->
            ageConfirmationPage.getAdultMask().shouldBe(visible)
        );
    }
}
