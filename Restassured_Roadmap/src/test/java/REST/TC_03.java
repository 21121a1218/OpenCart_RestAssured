package REST;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class TC_03 {
	@Test
void Postreq()
{
		RestAssured.baseURI="https://demoqa.com/Account/v1";
		RequestSpecification httprequest = RestAssured.given();
		JSONObject requestparams=new JSONObject();
		 requestparams.put("userName", "calveen2");
		    requestparams.put("password", "Calveen@2004"); 
		    httprequest.header("content-Type","application/json");
		    httprequest.body(requestparams.toJSONString());
		    Response response = httprequest.post("/user"); 
		    ResponseBody body = response.getBody();
		    System.out.println(response.getStatusLine());
		    System.out.println(body.asString());
		    int status=response.getStatusCode();
		    Assert.assertEquals(status, 201);
		    }
}
