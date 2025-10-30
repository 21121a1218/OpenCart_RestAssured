package Opencart;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Edit_Cart {
  
	@Test
	public void editcart()
	{
		RestAssured.baseURI = GlobalConfig.BASE_URL;

        RequestSpecification httpRequest = RestAssured.given();

        httpRequest.queryParam("api_token", GlobalConfig.API_TOKEN);

        httpRequest.multiPart("key", "GlobalConfig.Cart_ID");
        httpRequest.multiPart("quantity", "2");

        Response response = httpRequest.post("?route=api/cart/edit");

        System.out.println("Response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
	}
}
