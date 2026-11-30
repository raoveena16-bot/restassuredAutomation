import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Post_Request_AddPet {

	@Test
	void addNewPet() {
		
		//Specify the base URL to the RESTful web service
		RestAssured.baseURI = "https://petstore.swagger.io/v2";
		
		//Request object created to send the request to the server
		RequestSpecification httpRequest = RestAssured.given();
		
	//Request payload sending along with post request
		JSONObject requestParams = new JSONObject();
		requestParams.put("name", "doggieM");
		
		
		//Add a header stating the request body is a JSON
		httpRequest.header("Content-Type", "application/json");
	
		httpRequest.body(requestParams.toJSONString()); // attach above data to the request in JSON format
		
		
		//Response object created to receive the response
		Response response = httpRequest.request(Method.POST, "/pet");
		
		
		//Print the response in console window
		String responseBody = response.getBody().asString();
		System.out.println("Response Body is =>  " + responseBody);
		
		//Status code validation
		int statusCode = response.getStatusCode();
		System.out.println("Status Code is =>  " + statusCode);
		Assert.assertEquals(statusCode, 200);
		
		
		
	
		
		
		
	}

}
