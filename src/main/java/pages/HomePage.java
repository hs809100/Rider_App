package pages;

import io.appium.java_client.android.AndroidDriver;
import locators.Locators;
import org.openqa.selenium.By;
import utils.WaitUtils;

public class HomePage {

    private final AndroidDriver driver;
    private final WaitUtils wait;

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);  // default timeout 20 sec
    }

    public boolean isDisplayed() {
        return driver.findElement(Locators.Home_Page).isDisplayed();
    }

    public void enterOriginCity(String city) {

        wait.click(Locators.Click_From_City);
        wait.type(Locators.Enter_From_City, city);
        wait.click(Locators.Select_From_City(city));

        System.out.println("From city selected: " + city);
    }

    public void enterDestinationCity(String city) {

        wait.click(Locators.Click_To_City);
        wait.type(Locators.Enter_To_City, city);
        wait.click(Locators.Select_To_City(city));

        System.out.println("To city selected: " + city);
    }

    public void selectDate(String date) {

        wait.click(Locators.Open_Calendar);
        wait.click(Locators.Select_Date(date));

        System.out.println("Selected Date: " + date);
    }

    public void searchBus() {

        wait.click(Locators.Search_Bus_Button);
        System.out.println("Search button clicked");
    }
}
