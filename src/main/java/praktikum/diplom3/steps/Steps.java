package praktikum.diplom3.steps;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Steps {

    private static final Duration TIMEOUT = Duration.ofSeconds(10);

    private final WebDriver webDriver;

    public Steps(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    @Step("Открыть страницу: {url}")
    public Steps open(String url) {
        webDriver.get(url);
        return this;
    }

    @Step("Кликнуть по элементу: {element}")
    public Steps click(By element) {
        webDriver.findElement(element).click();
        return this;
    }

    @Step("Ввести текст «{text}» в элемент: {element}")
    public Steps enterText(By element, String text) {
        webDriver.findElement(element).sendKeys(text);
        return this;
    }

    @Step("Дождаться кликабельности и кликнуть по элементу: {element}")
    public Steps clickWhenClickable(By element) {
        new WebDriverWait(webDriver, TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(element))
                .click();
        return this;
    }

    @Step("Дождаться видимости элемента: {element}")
    public Steps waitForVisibility(By element) {
        new WebDriverWait(webDriver, TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(element));
        return this;
    }

    @Step("Дождаться видимости элемента: {element}")
    public Steps waitForVisibilityOrFail(By element, String errorMessage) {
        try {
            waitForVisibility(element);
        } catch (TimeoutException e) {
            throw new AssertionError(errorMessage, e);
        }
        return this;
    }

    @Step("Дождаться URL, содержащего: {urlPart}")
    public Steps waitForUrlContains(String urlPart) {
        new WebDriverWait(webDriver, TIMEOUT)
                .until(ExpectedConditions.urlContains(urlPart));
        return this;
    }

    @Step("Дождаться URL: {url}")
    public Steps waitForUrlToBe(String url) {
        new WebDriverWait(webDriver, TIMEOUT)
                .until(ExpectedConditions.urlToBe(url));
        return this;
    }

    @Step("Дождаться текста «{expectedText}» у элемента: {element}")
    public Steps waitForTextToBe(By element, String expectedText) {
        new WebDriverWait(webDriver, TIMEOUT)
                .until(ExpectedConditions.textToBe(element, expectedText));
        return this;
    }

    @Step("Получить текст элемента: {element}")
    public String getText(By element) {
        waitForVisibility(element);
        return webDriver.findElement(element).getText();
    }

    @Step("Получить текущий URL")
    public String getCurrentUrl() {
        return webDriver.getCurrentUrl();
    }
}
