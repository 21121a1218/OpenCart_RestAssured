package Opencart;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Order_Info {
@Test
public void order_info()
{
	RestAssured.baseURI = GlobalConfig.BASE_URL;

    RequestSpecification httpRequest = RestAssured.given();

    httpRequest.queryParam("api_token", GlobalConfig.API_TOKEN);

    Response response = httpRequest.get("?route=api/order/info&order_id=" + GlobalConfig.Order_ID);

    System.out.println("Response: " + response.asString());
    Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
    int orderIdFromResponse = response.jsonPath().getInt("order.order_id");
    System.out.println("✅ Order ID from response: " + orderIdFromResponse);

    Assert.assertEquals(orderIdFromResponse, GlobalConfig.Order_ID,
        "Order ID mismatch between placed order and order info");
}
}
