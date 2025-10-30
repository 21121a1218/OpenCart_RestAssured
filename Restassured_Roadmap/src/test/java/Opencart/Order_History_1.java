package Opencart;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

public class Order_History_1 extends BaseTest {

    @Test(description = "Verify that order history API returns 200 OK")
    public void verifyOrderHistory() {

        Response response = 
            given()
                .spec(requestSpecification)
            .when()
                .get("?route=api/order/history&order_id=" + GlobalConfig.Order_ID)
            .then()
                .extract().response();

        // Print response for debugging (optional)
        System.out.println("Response Body:\n" + response.asPrettyString());

        // Validate Status Code
        Assert.assertEquals(response.statusCode(), 200, "Expected HTTP 200 OK");

        // Optional body validations
        //Assert.assertTrue(response.asString().contains("order_id"), "Response should contain order_id");
    }
}
