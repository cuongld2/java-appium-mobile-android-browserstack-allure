package com.pages;

import com.core.Constants;
import com.core.UserActions;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ChromePage extends UserActions implements Constants {

    public ChromePage() {
        super();
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void navigate(String url){
        driver.get(url);
    }

    public void verifyUrl(String url){
        Assert.assertEquals(driver.getCurrentUrl(), url);
    }

}

