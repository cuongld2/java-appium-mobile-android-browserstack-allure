
package com.pages;

import com.core.Constants;
import com.core.UserActions;
import io.appium.java_client.pagefactory.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginPage extends UserActions implements Constants {

    @iOSXCUITFindBys(value = {@iOSXCUITBy(accessibility = "test-Username"), @iOSXCUITBy(xpath = "//XCUIElementTypeTextField[@name=\"test-Username\"]")})
    @AndroidFindBy(accessibility = "Continue as Employee")
    private WebElement continueAsEmployee;

    @iOSXCUITFindBys(value = {@iOSXCUITBy(accessibility = "test-Username"), @iOSXCUITBy(xpath = "//XCUIElementTypeTextField[@name=\"test-Username\"]")})
    @AndroidFindBy(accessibility = "Continue as Admin")
    private WebElement continueAsAdmin;

    @iOSXCUITFindBys(value = {@iOSXCUITBy(accessibility = "test-Username"), @iOSXCUITBy(xpath = "//XCUIElementTypeTextField[@name=\"test-Username\"]")})
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement organizationCode;

    @iOSXCUITFindBys(value = {@iOSXCUITBy(accessibility = "test-Username"), @iOSXCUITBy(xpath = "//XCUIElementTypeTextField[@name=\"test-Username\"]")})
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Register as Employee\"]")
    private WebElement registerEmployee;

    @iOSXCUITFindBys(value = {@iOSXCUITBy(accessibility = "test-Username"), @iOSXCUITBy(xpath = "//XCUIElementTypeTextField[@name=\"test-Username\"]")})
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Login here\"]")
    private WebElement loginHere;

    @iOSXCUITFindBys(value = {@iOSXCUITBy(accessibility = "test-Username"), @iOSXCUITBy(xpath = "//XCUIElementTypeTextField[@name=\"test-Username\"]")})
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]")
    private WebElement emailAddress;

    @iOSXCUITFindBys(value = {@iOSXCUITBy(accessibility = "test-Username"), @iOSXCUITBy(xpath = "//XCUIElementTypeTextField[@name=\"test-Username\"]")})
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.EditText[1]")
    private WebElement emailAddressFill;

    @iOSXCUITFindBy(accessibility = "test-Password")
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]")
    private WebElement password;

    @iOSXCUITFindBy(accessibility = "test-Password")
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.EditText[2]")
    private WebElement passwordFill;

    @iOSXCUITFindBy(accessibility = "test-Password")
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Login\"]")
    private WebElement loginButton;

    @iOSXCUITFindBy(accessibility = "test-Password")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Todays Stats\"]")
    private WebElement todayStats;

    public LoginPage() {
        super();
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    private void verifyLogin(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(todayStats));
        Assert.assertTrue(todayStats.isDisplayed());
    }

    public void login(String emailValue, String passwordValue, String role) throws InterruptedException {
        if (role.equals("EMPLOYEE")) {
            waitForElement(continueAsEmployee);
            click(continueAsEmployee);
        } else {
            waitForElement(continueAsAdmin);
            click(continueAsAdmin);
        }
        emailAddress.click();
        emailAddressFill.sendKeys(emailValue);
        passwordFill.click();
        passwordFill.sendKeys(passwordValue);
        click(loginButton);
        verifyLogin();
    }
}
