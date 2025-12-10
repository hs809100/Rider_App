package utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.function.Function;

public class WaitUtils {

    private final AndroidDriver driver;
    private final int timeout;
    private final int polling;

    public WaitUtils(AndroidDriver driver) {
        this(driver, 20, 500);
    }

    public WaitUtils(AndroidDriver driver, int timeoutInSec, int pollingInMillis) {
        this.driver = driver;
        this.timeout = timeoutInSec;
        this.polling = pollingInMillis;
    }

    private Wait<WebDriver> fluentWait() {
        return new FluentWait<WebDriver>(driver)   // <-- FIXED TYPE HERE
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofMillis(polling))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .ignoring(ElementClickInterceptedException.class);
    }

    public WebElement visible(By locator) {
        return fluentWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement clickable(By locator) {
        return fluentWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement presence(By locator) {
        return fluentWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public boolean invisible(By locator) {
        return fluentWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public boolean textContains(By locator, String text) {
        return fluentWait().until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    public void click(By locator) {
        clickable(locator).click();
    }
    public void click(WebElement element) {
        fluentWait().until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }
    public void type(By locator, String value) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(value);
    }

    public String getText(By locator) {
        return visible(locator).getText();
    }

    public WebElement androidUIAutomator(String selector) {
        return fluentWait().until(ExpectedConditions
                .visibilityOfElementLocated(AppiumBy.androidUIAutomator(selector)));
    }

    public WebElement accessibilityId(String id) {
        return fluentWait().until(ExpectedConditions
                .visibilityOfElementLocated(AppiumBy.accessibilityId(id)));
    }

    public <T> T until(Function<WebDriver, T> condition) {
        return fluentWait().until(condition);
    }
}
