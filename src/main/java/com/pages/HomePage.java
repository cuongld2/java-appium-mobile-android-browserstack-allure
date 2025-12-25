
package com.pages;

import com.core.Constants;
import com.core.UserActions;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class HomePage extends UserActions implements Constants {

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Records\n" + "Tab 3 of 5\"]")
    @iOSXCUITBy(xpath = "")
    private WebElement recordsMenu;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Presense Today\"]")
    @iOSXCUITBy(xpath = "")
    private WebElement presentToday;

    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.view.View[2]")
    @iOSXCUITBy(xpath = "")
    private WebElement pieGraph;


    public HomePage() {
        super();
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public HomePage checkRecords() {
        waitForElement(recordsMenu);
        click(recordsMenu);
        waitForElement(presentToday);
        return this;
    }

    public HomePage verifyStats() {
        waitForElement(pieGraph);
        Assert.assertTrue(pieGraph.isDisplayed());
        return this;
    }

}
