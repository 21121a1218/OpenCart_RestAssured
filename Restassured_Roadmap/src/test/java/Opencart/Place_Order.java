package Opencart;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Place_Order {

    @Test
    public void place_Order() {
        RestAssured.baseURI = GlobalConfig.BASE_URL;

        RequestSpecification httpRequest = RestAssured.given();
        httpRequest.queryParam("api_token", GlobalConfig.API_TOKEN);

        Response response = httpRequest.post("?route=api/order/add");

        System.out.println("Response: " + response.asString());

        int orderId = response.jsonPath().getInt("order_id");

        GlobalConfig.Order_ID = orderId;

        System.out.println(" Global Order_ID stored: " + GlobalConfig.Order_ID);

        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");

        
    }
}
