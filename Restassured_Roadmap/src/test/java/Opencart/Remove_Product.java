package Opencart;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Remove_Product {
@Test
public void removefrom_cart()
{
	RestAssured.baseURI = GlobalConfig.BASE_URL;

    RequestSpecification httpRequest = RestAssured.given();

    httpRequest.queryParam("api_token", GlobalConfig.API_TOKEN);

    httpRequest.multiPart("key", "GlobalConfig.Cart_ID");
    Response response = httpRequest.delete("?route=api/cart/remove");

    System.out.println("Response: " + response.asString());
    Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
}
}
