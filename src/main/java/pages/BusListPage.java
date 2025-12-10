package pages;

import io.appium.java_client.android.AndroidDriver;
import locators.Locators;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;

public class BusListPage {

    private final AndroidDriver driver;
    private final WaitUtils wait;

    public BusListPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);  // default timeout 20 sec
    }

    /** Check if bus list is displayed */
    public boolean isDisplayed() {
        return wait.visible(Locators.Bus_List).isDisplayed();
    }

    /** Select a service by index (default 0 if index invalid) */
    public void selectServiceByIndex(int index) {

        // Wait until at least one service is present
        wait.presence(Locators.Service_List);

        List<WebElement> serviceList = driver.findElements(Locators.Service_List);

        if (serviceList.isEmpty()) {
            throw new RuntimeException("❌ No services found in list");
        }

        // Ensure index is valid
        int safeIndex = (index < 0 || index >= serviceList.size()) ? 0 : index;

        // Wait until the specific element is clickable
        WebElement serviceToClick = serviceList.get(safeIndex);
        wait.click(serviceToClick);

        System.out.println("✅ Clicked service at index: " + safeIndex);
    }

    /** Overloaded method: click first service by default */
    public void selectService() {
        selectServiceByIndex(0);
    }

    public void selectServiceByStartTime(String targetTime) {
        List<WebElement> items = driver.findElements(Locators.Service_Start_Time(targetTime)); // a locator without @text

        for (WebElement item : items) {
            if (item.getText().trim().equalsIgnoreCase(targetTime)) {
                item.click();
                return;
            }
        }
        throw new RuntimeException("❌ No service found for start time: " + targetTime);
    }

    public void selectLowestPriceService() {

        wait.presence(Locators.Service_List);

        List<WebElement> services = driver.findElements(Locators.Service_List);
        List<WebElement> prices = driver.findElements(Locators.Service_Prices);

        int minIndex = 0;
        int minPrice = Integer.MAX_VALUE;

        for (int i = 0; i < prices.size(); i++) {

            String priceText = prices.get(i).getText()
                    .replaceAll("[^0-9]", ""); // remove all non-digits FAST

            int price = Integer.parseInt(priceText);

            if (price < minPrice) {
                minPrice = price;
                minIndex = i;
            }
        }

        System.out.println("⚡ Clicking lowest priced service: Rs. " + minPrice + " (index " + minIndex + ")");

        services.get(minIndex).click();
    }




}
