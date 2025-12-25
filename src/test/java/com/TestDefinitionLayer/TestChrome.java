package com.TestDefinitionLayer;

import com.core.UserActions;
import com.pages.ChromePage;
import com.pages.HomePage;
import com.pages.LoginPage;
import com.reporting.ExtentReports.ExtentTestManager;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestChrome extends UserActions {

    @Link("Test")
    @Feature("test")
    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Chrome Test")
    @Parameters({"url"})
    public void Test_Chrome(String url) {

        System.out.println("Success");

//        ChromePage chromePage = new ChromePage();
//
//        ExtentTestManager.getTest().setDescription("Verify chrome url");
//
//        try {
//            chromePage.navigate(url);
//            chromePage.verifyUrl(url);
//            // CreateImageDoc(TCname);
//        } catch (Exception e) {
//            catchBlock(e);
//        } finally {
//            ExtentTestManager.endTest();
//        }

    }
}
