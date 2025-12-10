package base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import utils.ConfigReader;
import utils.PermissionHandler;

import java.net.URL;
import java.time.Duration;

public class DriverFactory {

    private static final ThreadLocal<AndroidDriver> driver = new ThreadLocal<>();

    public static void initDriver() throws Exception {
        // If driver already exists, do not start a new session
        if (driver.get() != null) return;

        ConfigReader.loadConfig(); // Load configuration file

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName(ConfigReader.get("deviceName"))
                .setUdid(ConfigReader.get("udid"))
                .setAppPackage(ConfigReader.get("appPackage"))
                .setAppActivity(ConfigReader.get("appActivity"))
                .eventTimings() // Enables detailed Appium event logging
                .setNoReset(Boolean.parseBoolean(ConfigReader.get("noReset")))
                .setNewCommandTimeout(Duration.ofSeconds(
                        Integer.parseInt(ConfigReader.get("commandTimeout")))
                );

        AndroidDriver androidDriver = new AndroidDriver(
                new URL(ConfigReader.get("serverURL")), options
        );

        androidDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.set(androidDriver);

        // Handle permission popups automatically (optional)
        PermissionHandler.handleIfPopup(androidDriver);
    }

    public static AndroidDriver getDriver() {
        if (driver.get() == null) {
            throw new IllegalStateException("Driver is not initialized. Call initDriver() first.");
        }
        return driver.get();
    }

    public static void quitDriver() {
        try {
            if (driver.get() != null) {
                driver.get().quit();
            }
        } finally {
            driver.remove();
        }
    }
}
