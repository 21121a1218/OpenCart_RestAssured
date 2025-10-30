package Opencart;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Set_Cutsomer {
	@Test
	public void customer_info()
	{
		RestAssured.baseURI = GlobalConfig.BASE_URL;

        RequestSpecification httpRequest = RestAssured.given();

        httpRequest.queryParam("api_token", GlobalConfig.API_TOKEN);

        httpRequest.multiPart("firstname", "Varu");
        httpRequest.multiPart("lastname", "stephen");
        httpRequest.multiPart("email", "demo@gmail.com");
        httpRequest.multiPart("telephone", "+91 7878787878");

        Response response = httpRequest.post("?route=api/customer");

        System.out.println("Response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
	}
}
