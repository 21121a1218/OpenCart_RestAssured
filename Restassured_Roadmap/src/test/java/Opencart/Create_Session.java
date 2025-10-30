package Opencart;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Create_Session {

    @Test
    public void loginAPI() {
        RestAssured.baseURI = GlobalConfig.BASE_URL;

        RequestSpecification httpRequest = RestAssured.given();
        httpRequest.multiPart("username", "admin");
        httpRequest.multiPart("key", "AI6T7uBkzFX5hBDQvWshV2xz0nKL5CbT07r7gaTL6J8urJaRyNjvH0XGPsbDRxpLbIqgzlAjiBOPM0BFrdVFEyhjlSpbbgVFkpo5RFr6la0APS6GfQTO0esQq36Lr02ASzJ6GIX7txs7M6PZEoOVcLPgMA14RtsvP2sqyGDsj3sQGlk8Sdwf8AKW3XTXDM64VGw2tPzh5qMQqQxPaC0hXdbSoXCdJvHT6srqDXpKo4Pzesq2yFuBBDoj3ZlhkK3h");

        Response response = httpRequest.post("?route=api/login");

        System.out.println("Response: " + response.asString());
        
        //  Assert status code
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");

        // Assert response contains success or api_token
        String responseBody = response.asString();
        Assert.assertTrue(
            responseBody.contains("success") || responseBody.contains("api_token"),
            "❌ Login response does not contain expected 'success' or 'api_token'"
        );

        //Extract token and store globally
        String token = response.jsonPath().getString("api_token");
        GlobalConfig.API_TOKEN = token;

        System.out.println("Token stored globally: " + GlobalConfig.API_TOKEN);
    }
}
