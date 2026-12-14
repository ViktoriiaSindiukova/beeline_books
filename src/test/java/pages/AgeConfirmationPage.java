package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;

public class AgeConfirmationPage {

    private final SelenideElement ageConfirmationButton = $(".thin.lightGrey.w-fw.ptb-20.button");
    private final SelenideElement adultMask = $(".adultMask");

    public SelenideElement getAgeConformationButton() {
        return ageConfirmationButton;
    }

    public SelenideElement getAdultMask() {
        return adultMask;
    }
}
