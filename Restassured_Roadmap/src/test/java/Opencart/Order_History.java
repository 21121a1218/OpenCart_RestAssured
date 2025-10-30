package Opencart;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Order_History {
	@Test
	public void order_history()
	{
		RestAssured.baseURI = GlobalConfig.BASE_URL;

	    RequestSpecification httpRequest = RestAssured.given();

	    httpRequest.queryParam("api_token", GlobalConfig.API_TOKEN);

	    Response response = httpRequest.get("?route=api/order/history&order_id=" + GlobalConfig.Order_ID);

	    System.out.println("Response: " + response.asString());
	    Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");

	}

}
