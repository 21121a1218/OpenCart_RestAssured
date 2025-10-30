package Opencart;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Get_CartContent {

	@Test
	public void cartcontent()
	{

        RestAssured.baseURI = GlobalConfig.BASE_URL;

        RequestSpecification httpRequest = RestAssured.given();

        httpRequest.queryParam("api_token", GlobalConfig.API_TOKEN);

        httpRequest.multiPart("product_id", "44");
        httpRequest.multiPart("quantuty", "1");

        Response response = httpRequest.get("?route=api/cart/products");
        System.out.println("Response: " + response.asString());
        String cartid = response.jsonPath().getString("cart_id");
        GlobalConfig.Cart_ID = cartid;
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
        
	}
}
