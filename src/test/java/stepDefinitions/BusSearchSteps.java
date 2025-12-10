package stepDefinitions;

import base.DriverFactory;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pages.HomePage;

public class BusSearchSteps {

    private AndroidDriver driver = DriverFactory.getDriver();
    private HomePage homePage = new HomePage(driver);

    @Given("the user is on Home screen")
    public void userOnHomeScreen() {
        // Verify that home screen is displayed
        Assert.assertTrue(homePage.isDisplayed(), "Home screen is not displayed");
    }

    @When("the user enters origin city {string}")
    public void enterOriginCity(String origin) {
        homePage.enterOriginCity(origin);
    }

    @And("the user enters destination city {string}")
    public void enterDestinationCity(String destination) {
        homePage.enterDestinationCity(destination);
    }

    @And("the user selects date {string}")
    public void selectDate(String date) {
        homePage.selectDate(date);
    }

    @And("the user clicks search bus")
    public void clickSearchBus() {
        homePage.searchBus();
    }

//    @Then("buses should be displayed in search results")
//    public void verifySearchResults() {
//        Assert.assertTrue(resultsPage.areBusesDisplayed(), "No buses found in search results");
//    }
}
