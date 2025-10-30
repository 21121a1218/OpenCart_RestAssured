package Opencart;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Payment_Method {
  @Test
  public void set_paymentMethod()
  {
	  RestAssured.baseURI = GlobalConfig.BASE_URL;

      RequestSpecification httpRequest = RestAssured.given();

      httpRequest.queryParam("api_token", GlobalConfig.API_TOKEN);

      httpRequest.multiPart("payment_method", "cod");
 
      Response response = httpRequest.post("?route=api/payment/method");

      System.out.println("Response: " + response.asString());
      Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
  }
}
