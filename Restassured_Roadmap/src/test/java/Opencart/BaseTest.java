package Opencart;

import org.testng.annotations.BeforeClass;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BaseTest {
    protected RequestSpecification requestSpecification;

    @BeforeClass
    public void setup() {
        requestSpecification = new RequestSpecBuilder()
                .setBaseUri(GlobalConfig.BASE_URL)
                .setContentType(ContentType.JSON)
                .addQueryParam("api_token", GlobalConfig.API_TOKEN)
                .addFilter(new AllureRestAssured())
                .build();
    }
}

