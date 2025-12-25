
package com.ServiceLayer;

import com.core.ApiActions;
import com.reporting.ExtentReports.ExtentTestManager;
import io.qameta.allure.Feature;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class API_Test<T> extends ApiActions<T> {

    @BeforeClass
    public void SetUp(){
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
    }

    @Feature("")
    @Test(description = "Create New Pet")
    @SuppressWarnings("unchecked")
    public void CreateNewPet() {
//        ExtentTestManager.getTest().setDescription("Demo Service");

        try {
            JSONObject params = new JSONObject();
            List<String> photoUrls = List.of("url1", "url2", "url3");
            JSONObject category = new JSONObject();
            JSONObject tag1 = new JSONObject();
            tag1.put("id","1");
            tag1.put("name","abc");
            category.put("id","99999");
            category.put("name", "TestPet1");
            params.put("name", "name");
            params.put("photoUrls",photoUrls);
            params.put("id", "18934561245");
            params.put("category", category);
            params.put("tags", List.of(tag1));
            params.put("status", "available");
            Response response = httpPost(params, "/pet");
            Assert.assertEquals(getStatusCode(response) /*actual value*/, 200 /*expected value*/, "Correct status code returned");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ExtentTestManager.endTest();
        }

    }

    @Feature("")
    @Test(description = "Create New Pet")
    @SuppressWarnings("unchecked")
    @Parameters({"petId"})
    public void FindPetById(String petId) {
//        ExtentTestManager.getTest().setDescription("Demo Service");

        try {

            Response response = httpGet("/pet" + "/" + petId);
            Assert.assertEquals(getStatusCode(response) /*actual value*/, 201 /*expected value*/, "Correct status code returned");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ExtentTestManager.endTest();
        }

    }
}
