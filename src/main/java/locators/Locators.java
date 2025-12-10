package locators;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class Locators {

    //Login
    public static final By Enter_Phone_Number = AppiumBy.xpath("//android.widget.EditText[@resource-id=\"com.yolo.bus.service:id/etMobileNumber\"]");
    public static final By Login_Button = AppiumBy.xpath("//android.widget.Button[@resource-id=\"com.yolo.bus.service:id/btLogin\"]");
    public static final By Enter_OTP = AppiumBy.xpath("//android.widget.EditText[@resource-id=\"com.yolo.bus.service:id/otp_view\"]");

    //Permission Widget
    public static final By Permission_Deny = AppiumBy.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_deny_button\"]");
    public static final By Permission_Allow = AppiumBy.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]");

    public static final By Permission_Required_OK = AppiumBy.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]");
    public static final By Permission_Required_CANCEL = AppiumBy.xpath("//android.widget.Button[@resource-id=\"android:id/button2\"]");

    //Home Page

    public static final By Home_Page = AppiumBy.id("com.yolo.bus.service:id/ivHeader");
    public static final By Click_From_City = AppiumBy.id("com.yolo.bus.service:id/llStartPoint");
    public static final By Enter_From_City = AppiumBy.xpath("//android.widget.EditText[@resource-id=\"com.yolo.bus.service:id/etSearch\"]");
    public static By Select_From_City(String cityName) {
        return AppiumBy.xpath("//android.widget.TextView[@resource-id='com.yolo.bus.service:id/tvCityName' and @text='" + cityName + "']");
    }
    public static final By Click_To_City = AppiumBy.id("com.yolo.bus.service:id/llEndPoint");
    public static final By Enter_To_City = AppiumBy.xpath("//android.widget.EditText[@resource-id=\"com.yolo.bus.service:id/etSearch\"]");
    public static  By Select_To_City(String cityName) {
        return AppiumBy.xpath("//android.widget.TextView[@resource-id=\"com.yolo.bus.service:id/tvCityName\" and @text=\"Mathura\"]");
    }

    public static final By Open_Calendar = AppiumBy.xpath("//android.widget.TextView[@resource-id=\"com.yolo.bus.service:id/tvDateDropDown\"]");
    public static  By Select_Date(String date) {
        return AppiumBy.xpath("//android.widget.TextView[@resource-id='com.yolo.bus.service:id/dayLabel' and @text='"+date+"']");
    }

    public static final By Search_Bus_Button = AppiumBy.xpath("//android.widget.Button[@resource-id=\"com.yolo.bus.service:id/btSearchBuses\"]");



    public static final By More_Icon = AppiumBy.xpath("//android.widget.FrameLayout[@content-desc=\"More\"]");

    //BusList Page

    public static final By Bus_List = AppiumBy.id("com.yolo.bus.service:id/rvBusList");
    public static final By Service_List = AppiumBy.xpath("//androidx.appcompat.widget.LinearLayoutCompat[@resource-id='com.yolo.bus.service:id/llStartPoint']");
    public static By Service_Start_Time(String time) {
        return AppiumBy.xpath("//android.widget.TextView[@resource-id='com.yolo.bus.service:id/tvStartCodePoint' and contains(@text,'" + time + "')]");
    }
    public static By Service_End_Time(String time) {
        return AppiumBy.xpath("//android.widget.TextView[@resource-id='com.yolo.bus.service:id/tvEndCodePoint' and contains(@text,'" + time + "')]");
    }
    public static final By Service_Prices = AppiumBy.id("com.yolo.bus.service:id/tvAmount");

    //  public static final By Service_Vacant_Seats

    //More Page
    public static final By Login = AppiumBy.xpath("//android.view.ViewGroup[@resource-id=\"com.yolo.bus.service:id/layout_logout\"]");



}
