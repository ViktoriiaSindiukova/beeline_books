package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class AIRecommendationsPage {

    private final SelenideElement searchPageAIButton = $(".thin.violet.searchPageAI.button");
    private final SelenideElement aiSearchPanel = $(".AISearchPanel_aiInput__m0Nmw");
    private final SelenideElement aiSearchPanelButton = $(".plr-20.ptb-15.w-300.violet.horizontalIcon.hic-ml--16.hic-h-32.hic-mtb--6.button");
    private final SelenideElement aiSummary = $(".aiSumary");
    private final SelenideElement ageConfirmationButton = $(".thin.w-fw.ptb-20.button");
    private final ElementsCollection bookCovers = $$(".AIResponse_aiBookCovers__RophL > .AIResponse_bookCover__GhEOS");

    @Step("Подтверждаем возраст")
    public void openWebAndSubmitAgeConformation() {
        open("/");
        ageConfirmationButton.shouldBe(visible).click();
    }

    @Step("Открываем окно для взаимодействия с AI")
    public void openAIPanel() {
        open("/search");
        searchPageAIButton.click();
    }

    @Step("Вводим запрос")
    public void enterPrompt(String someText) {
        aiSearchPanel.setValue(someText);
    }

    @Step("Нажимаем \"Найти книгу\"")
    public void submit() {
        aiSearchPanelButton.click();
    }

    public SelenideElement getAiSummary() {
        return aiSummary;
    }

    public List<String> getRecommendations() {
        return Arrays.stream(aiSummary.getText().split("\\R"))
                .map(String::trim)
                .filter(line -> line.matches("^\\d+\\.\\s*.+"))
                .map(line -> line.replaceFirst("^\\d+\\.\\s*", ""))
                .toList();
    }

    @Step("Достаём ссылку на книгу")
    public List<String> getBookLinks() {
        List<String> links = new ArrayList<>();

        for (SelenideElement cover : bookCovers) {
            String link = cover.$("a").getAttribute("href");
            links.add(link);
        }

        return links;
    }
}
