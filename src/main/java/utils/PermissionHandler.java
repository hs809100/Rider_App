package utils;
import locators.Locators;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class PermissionHandler {

    private static boolean isVisible(AndroidDriver driver, By locator) {
        return !driver.findElements(locator).isEmpty();
    }
    public static void allowAll(AndroidDriver driver) {
        try {
            if (isVisible(driver, Locators.Permission_Allow)) {
                driver.findElement(Locators.Permission_Allow).click();
                System.out.println("Permission granted");
            }
        } catch (Exception ignore) {}
    }

    public static void denyAll(AndroidDriver driver) {
        try {
            if (isVisible(driver, Locators.Permission_Deny)) {
                driver.findElement(Locators.Permission_Deny).click();
                driver.findElement(Locators.Permission_Required_CANCEL).click();
                System.out.println("Permission denied");
            }
        } catch (Exception ignore) {}
    }

    public static void handleIfPopup(AndroidDriver driver) {
        allowAll(driver);
        denyAll(driver);
    }
}
