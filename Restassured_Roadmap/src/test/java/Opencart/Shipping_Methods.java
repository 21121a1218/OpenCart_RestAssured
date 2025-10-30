package Opencart;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Shipping_Methods {
	@Test
	public void get_Shippingmethods()
	{
		RestAssured.baseURI = GlobalConfig.BASE_URL;

        RequestSpecification httpRequest = RestAssured.given();

        httpRequest.queryParam("api_token", GlobalConfig.API_TOKEN);
        Response response = httpRequest.get("?route=api/shipping/methods");

        System.out.println("Response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
	}

}
