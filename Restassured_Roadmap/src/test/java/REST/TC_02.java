package REST;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class TC_02 {
	@Test
void Postreq()
{
		RestAssured.baseURI="https://api-uat.fastays.com/search";
		RequestSpecification httprequest = RestAssured.given();
		JSONObject requestparams=new JSONObject();
		 requestparams.put("checkInDate", "2025-09-21");
	        requestparams.put("checkOutDate", "2025-09-22");
	        requestparams.put("cityId", "Agra,   Uttar Pradesh-100589");
	        requestparams.put("guestNationalityCountry", "IN");

	        // Rooms object
	        JSONObject room = new JSONObject();
	        room.put("adults", 2);
	        room.put("children", 2);

	        JSONArray childrenAges = new JSONArray();
	        childrenAges.add("2");
	        childrenAges.add("3");
	        room.put("childrenAges", childrenAges);

	        JSONArray roomsArray = new JSONArray();
	        roomsArray.add(room);
	        requestparams.put("rooms", roomsArray);

	        // Filters (empty)
	        JSONArray filters = new JSONArray();
	        requestparams.put("filters", filters);
 
		    httprequest.header("content-Type","application/json");
		    httprequest.body(requestparams.toJSONString());
		    Response response = httprequest.post("/hotel/list"); 
		    ResponseBody body = response.getBody();
		    System.out.println(response.getStatusLine());
		    System.out.println(body.asString());
		    int status=response.getStatusCode();
		    Assert.assertEquals(status, 200);
		    String header=response.header("Pragma");
		    System.out.println(header);
		    Assert.assertEquals(header, "no-cache");
		    }
}
