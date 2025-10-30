package Opencart;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Shipping_Method {
	@Test
	public void set_shipping_Method()
	{
		RestAssured.baseURI = GlobalConfig.BASE_URL;

        RequestSpecification httpRequest = RestAssured.given();
        
        httpRequest.queryParam("api_token", GlobalConfig.API_TOKEN);
        httpRequest.multiPart("shipping_method", "flat.flat");
        Response response = httpRequest.post("?route=api/shipping/method");

        System.out.println("Response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
	}
}
