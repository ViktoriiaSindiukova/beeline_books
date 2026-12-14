package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class BookSearchPage {

    private final SelenideElement ageConfirmationButton = $(".thin.w-fw.ptb-20.button");
    private final SelenideElement searchButton = $("a[href='/search']");
    private final SelenideElement searchResult = $(".searchResult");
    private final SelenideElement searchInput = $(".searchInput input");
    private final ElementsCollection resultBooksTitles = $$(".bookContainerHorisontal-title");
    private final ElementsCollection resultBooksAuthors = $$(".bookContainerHorisontal-author");

    @Step("Подтверждаем возраст")
    public void openWebAndSubmitAgeConformation() {
        open("/");
        ageConfirmationButton.shouldBe(visible).click();
    }

    @Step("Переходим на страницу поиска")
    public void openSearchPage() {
        searchButton.click();
    }

    public void setBookName(String book) {
        searchInput.setValue(book).pressEnter();
    }

    public SelenideElement getSearchResult() {
        return searchResult;
    }

    public ElementsCollection getTitles() {
        return resultBooksTitles;
    }

    public ElementsCollection getAuthors() {
        return resultBooksAuthors;
    }
}
