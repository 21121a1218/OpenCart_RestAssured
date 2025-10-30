package Opencart;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;


public class Add_Cart {
	 @Test
	    public void addOrder() {

	        RestAssured.baseURI = GlobalConfig.BASE_URL;

	        RequestSpecification httpRequest = RestAssured.given();

	        httpRequest.queryParam("api_token", GlobalConfig.API_TOKEN);

	        httpRequest.multiPart("product_id", "44");
	        httpRequest.multiPart("quantuty", "1");

	        Response response = httpRequest.post("?route=api/cart/add");

	        System.out.println("Response: " + response.asString());
	        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
	    } 
}
