package com.browserstack;

import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;


public class AppiumTest {

    public AndroidDriver driver;

//    @BeforeMethod(alwaysRun=true)
//    public void setUp() throws Exception {
//        MutableCapabilities capabilities = new UiAutomator2Options();
//        driver = new AndroidDriver(new URL("http://hub.browserstack.com/wd/hub"),capabilities);
//    }

    @BeforeMethod(alwaysRun=true)
    public void setUp() throws Exception {
        DesiredCapabilities caps = new DesiredCapabilities();
        HashMap<String, Object> browserstackOptions = new HashMap<String, Object>();

        // Set your access credentials

        browserstackOptions.put("userName", System.getenv("BROWSERSTACK_USERNAME"));
        browserstackOptions.put("accessKey", System.getenv("BROWSERSTACK_ACCESS_KEY"));

        // Set other BrowserStack capabilities
        browserstackOptions.put("appiumVersion", "1.22.0");
        browserstackOptions.put("projectName", "First Java Project");
        browserstackOptions.put("buildName", "browserstack-build-1");
        browserstackOptions.put("sessionName", "first_test");

        // Passing browserstack capabilities inside bstack:options
        caps.setCapability("bstack:options", browserstackOptions);

        // Set URL of the application under test
        caps.setCapability("app", "bs://72414e07d08e4bf57c9b9fc35abb323990db98fe");

        // Specify deviceName and platformName for testing
        caps.setCapability("deviceName", "Samsung Galaxy S23");
        caps.setCapability("platformName", "android");
        caps.setCapability("platformVersion", "13.0");
        System.out.println(browserstackOptions);
        System.out.println(caps);

        // Initialise the remote Webdriver using BrowserStack remote URL
        // and desired capabilities defined above
        driver = new AndroidDriver(
                new URL("http://hub.browserstack.com/wd/hub"),
                caps
        );
    }

//    @AfterMethod(alwaysRun=true)
//    public void tearDown() throws Exception {
//        driver.quit();
//    }
@AfterMethod
public void tearDown(ITestResult result) {
    if (driver != null) {
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        String status = result.isSuccess() ? "passed" : "failed";
        String reason = result.getThrowable() != null ? result.getThrowable().getMessage() : "Assertions passed";

        jse.executeScript("browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\": \"" + status + "\", \"reason\": \"" + reason + "\"}}");
        driver.quit();
    }
}
}
