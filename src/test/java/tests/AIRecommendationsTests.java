package tests;

import data.FormData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Configuration.baseUrl;
import static io.qameta.allure.Allure.step;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Проверки рекомендаций от AI помошника")
public class AIRecommendationsTests extends BaseTest{

    private FormData formData;

    @BeforeEach
    void openTextBox() {
        formData = new FormData();
        aiRecommendationsPage.openWebAndSubmitAgeConformation();
        aiRecommendationsPage.openAIPanel();
    }

    @Test
    @DisplayName("В рекомендациях AI отсутствуют дубликаты книг")
    void shouldBeNotDuplicatesInTheRecommendations() {
        step("Отправляем запрос в AI-поиск", this::sendRequest);

        step("Ожидаем ответ AI", this::waitAnswer);

        step("Проверяем результат на отсутсвие дубликатов", () -> {
            List<String> recommendations = aiRecommendationsPage.getRecommendations();
            Set<String> uniqueRecommendations = new HashSet<>(recommendations);

            assertEquals(
                    recommendations.size(),
                    uniqueRecommendations.size(),
                    "В рекомендациях AI обнаружены дубликаты"
            );
        });
    }

    @Test
    @DisplayName("У каждой рекомендованной книги есть ссылка на страницу книги")
    void shouldHaveLinksForAllRecommendedBooks() {
        step("Отправляем запрос в AI-поиск", this::sendRequest);

        step("Ожидаем ответ AI", this::waitAnswer);

        step("Проверяем ссылки на книги", () -> {
            List<String> bookLinks = aiRecommendationsPage.getBookLinks();

            step("Провенряем адрес ссылки", () -> {
                assertFalse(
                        bookLinks.isEmpty(),
                        "AI не вернул ссылки на рекомендованные книги"
                );

                for (String link : bookLinks) {
                    assertFalse(link.isBlank(), "Ссылка не должна быть пустой");
                    assertTrue(link.startsWith(baseUrl + "/book/"),
                            "Ссылка должна вести на страницу книги: " + link);
                }
            });
        });
    }

    private void waitAnswer() {
        aiRecommendationsPage.getAiSummary()
                .shouldBe(visible, Duration.ofSeconds(60));
    }

    private void sendRequest() {
        aiRecommendationsPage.enterPrompt(formData.recommendationPrompt);
        aiRecommendationsPage.submit();
    }
}
