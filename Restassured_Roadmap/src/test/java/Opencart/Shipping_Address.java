package Opencart;
import org.testng.Assert;
import org.testng.annotations.Test;

import Opencart.GlobalConfig;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Shipping_Address {

	@Test
	public void shipping_Address()
	{
		RestAssured.baseURI = GlobalConfig.BASE_URL;

        RequestSpecification httpRequest = RestAssured.given();

        httpRequest.queryParam("api_token", GlobalConfig.API_TOKEN);

        httpRequest.multiPart("firstname", "Varu");
        httpRequest.multiPart("lastname", "stephen");
        httpRequest.multiPart("address_1", "HSR Layout");
        httpRequest.multiPart("city", "DE");
        httpRequest.multiPart("country_id", "IND");
        httpRequest.multiPart("zone_id", "1483");

        Response response = httpRequest.post("?route=api/shipping/address");

        System.out.println("Response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
	}
}