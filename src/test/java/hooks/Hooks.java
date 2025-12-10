package hooks;

import base.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import utils.ExtentManager;

public class Hooks {

    private static ExtentReports extent;
    public static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Before
    public void setup(Scenario scenario) throws Exception {
        // Initialize ExtentReports
        if (extent == null) {
            extent = ExtentManager.getInstance();
        }

        // Create test entry in report
        ExtentTest extentTest = extent.createTest(scenario.getName());
        test.set(extentTest);

        // Launch App
        DriverFactory.initDriver();
        System.out.println("🚀 App Launched Successfully!");
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failure Screenshot");

                // Attach screenshot to Extent
                test.get().fail("Test Failed",
                        com.aventstack.extentreports.MediaEntityBuilder.createScreenCaptureFromBase64String(
                                java.util.Base64.getEncoder().encodeToString(screenshot)).build());
            } else {
                test.get().pass("Test Passed");
            }
        } catch (Exception e) {
            System.out.println("❌ Screenshot Capture Failed: " + e.getMessage());
        } finally {
            // Quit driver
            DriverFactory.quitDriver();
            System.out.println("📌 App Closed & Driver Quit");

            // Flush report
            extent.flush();
        }
    }
}
