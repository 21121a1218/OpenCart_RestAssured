package REST;
import org.testng.annotations.Test;
import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC_01 {
@Test
public void getweather()
{
	RestAssured.baseURI="https://api-uat.fastays.com/search/city";
	RequestSpecification httprequest = RestAssured.given();
	Response response=httprequest.request(Method.GET,"/list?product=HOTEL");
	String responseBody=response.getBody().asString();
	System.out.println(responseBody);
	int responsestatus=response.getStatusCode();
	System.out.println(responsestatus);
	String header=response.header("Content-Type");
	System.out.println(header);
	Assert.assertEquals(responsestatus, 200);
	Assert.assertEquals(header,"application/json","wrong header");
			}
}
