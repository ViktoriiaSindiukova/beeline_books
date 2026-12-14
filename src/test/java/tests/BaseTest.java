package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import helpers.Attach;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import pages.AIRecommendationsPage;
import pages.AgeConfirmationPage;
import pages.BookSearchPage;

import java.util.Map;

import static com.codeborne.selenide.Configuration.*;
import static com.codeborne.selenide.Configuration.browser;
import static com.codeborne.selenide.Configuration.browserVersion;
import static com.codeborne.selenide.Configuration.headless;
import static com.codeborne.selenide.Configuration.remote;
import static com.codeborne.selenide.Selenide.closeWebDriver;

public class BaseTest {

    AIRecommendationsPage aiRecommendationsPage = new AIRecommendationsPage();
    AgeConfirmationPage ageConfirmationPage = new AgeConfirmationPage();
    BookSearchPage bookSearchPage =  new BookSearchPage();

    @BeforeAll
    static void setupEnvironment() {
        browser = System.getProperty("browser", "chrome");
        browserSize = System.getProperty("browserSize","1920x1080");
        baseUrl = System.getProperty("baseUrl", "https://books.beeline.ru");
        remote = System.getProperty("remoteUrl", "https://user1:1234@selenoid.qa.guru/wd/hub");
        browserVersion = System.getProperty("browserVersion", "");
        headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        addBrowserOptions(browser);

        System.out.println("=== SELENIDE CONFIG ===");
        System.out.println("browser: " + browser);
        System.out.println("browserVersion: [" + browserVersion + "]");
        System.out.println("remote is set: " + (remote != null && !remote.isBlank()));
        System.out.println("headless: " + headless);
        System.out.println("browserSize: " + browserSize);
        System.out.println("capabilities: " + browserCapabilities.asMap());

        SelenideLogger.addListener(
                "Allure", new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true)
        );
    }

    @AfterEach
    void tearDown() {
        Attach.screenshotAs("Allure");
        Attach.browserConsoleLogs();
        Attach.addVideo();
        closeWebDriver();
    }

    private static void addBrowserOptions(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--disable-dev-shm-usage", "--no-sandbox");
                chromeOptions.setCapability("selenoid:options", getSelenoidOptions());
                Configuration.browserCapabilities = chromeOptions;
                break;

            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.setCapability("selenoid:options", getSelenoidOptions());
                Configuration.browserCapabilities = firefoxOptions;
                break;

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }

    private static Map<String, Object> getSelenoidOptions() {
        return Map.of(
                "enableVNC", true,
                "enableVideo", true
        );
    }
}
