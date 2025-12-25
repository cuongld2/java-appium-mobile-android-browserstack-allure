package com.TestDefinitionLayer;

import com.core.UserActions;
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

public class TestStats extends UserActions {

    @BeforeClass
    @Parameters({"email", "password", "role"})
    public void Login(String email, String password, String role){
        LoginPage loginPage = new LoginPage();

        try {
            loginPage.login(email, password,role);
        } catch (Exception e) {
            catchBlock(e);
        } finally {
            ExtentTestManager.endTest();
        }
    }

    @Link("Test")
    @Feature("test")
    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Stats Test")
    public void Test_Stats() {

        String TCname = "TC_Test_Stats";

        HomePage homePage = new HomePage();

        ExtentTestManager.getTest().setDescription("Verify stats");

        try {
            homePage.verifyStats();
            // CreateImageDoc(TCname);
        } catch (Exception e) {
            catchBlock(e);
        } finally {
            ExtentTestManager.endTest();
        }

    }
}
