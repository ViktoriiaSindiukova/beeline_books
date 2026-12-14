package tests;

import data.FormData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static io.qameta.allure.Allure.step;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Проверки поиска книг")
public class BookSearchTests extends BaseTest {

    private FormData formData;

    @BeforeEach
    void openTextBox() {
        formData = new FormData();
        bookSearchPage.openWebAndSubmitAgeConformation();
        bookSearchPage.openSearchPage();
    }

    @Test
    @DisplayName("Поиск книги по названию")
    void shouldBePerformedSearchByBookName() {
        step("Вводим название книги", () ->
                bookSearchPage.setBookName(formData.book)
        );

        step("Ожидаем появление результата", this::waitForSearchResults);

        step("Проверяем наличие книги в результатах поиска", () -> {
            assertTrue(
                    bookSearchPage.getTitles().stream()
                            .anyMatch(title -> title.getText().contains(formData.book)),
                    "В результатах поиска не найдена книга: " + formData.book
            );
        });
    }

    @Test
    @DisplayName("Поиск книг по имени автора")
    void shouldBePerformedSearchByAuthor() {
        step("Вводим автора", () ->
                bookSearchPage.setBookName(formData.author)
        );

        step("Ожидаем появление результата", this::waitForSearchResults);

        step("Проверяем наличие книг автора в результатах поиска", () -> {
            assertTrue(
                    bookSearchPage.getAuthors().stream()
                            .anyMatch(author -> author.getText().contains(formData.author)),
                    "В результатах поиска не найден автор: " + formData.author
            );
        });
    }

    private void waitForSearchResults() {
        bookSearchPage.getSearchResult().shouldBe(visible, Duration.ofSeconds(60));
    }
}
