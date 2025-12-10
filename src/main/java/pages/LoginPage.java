package pages;
import locators.Locators;
import io.appium.java_client.android.AndroidDriver;

public class LoginPage {

    private AndroidDriver driver;

    //  Constructor
    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
    }

    //  Page Actions
    public void enterMobile(String mobile) {
        driver.findElement(Locators.Enter_Phone_Number).sendKeys(mobile);
        System.out.println("Entered mobile number → " + mobile);
    }

    public void tapContinue() {
        driver.findElement(Locators.Login_Button).click();
        System.out.println("Clicked Continue");
    }

    public void enterOtp(String otp) {
        driver.findElement(Locators.Enter_OTP).sendKeys(otp);
        System.out.println("Entered OTP");
    }

    //  Combined Action (full login)
    public void login(String mobile, String otp) {
        enterMobile(mobile);
        tapContinue();
        enterOtp(otp);
    }

}
