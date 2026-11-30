import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GET_Request_ValidatingJsonResponse {
	
	@Test
	public void validatePetDetails() {
        
		//
	    RestAssured.baseURI = "https://petstore.swagger.io/v2/pet";

	    Response response =
	            RestAssured.given()
	                    .request(Method.GET,
	                    "/findByStatus?status=available");

	    System.out.println(response.getBody().asPrettyString());

	    Assert.assertEquals(response.getStatusCode(), 200);

	    Assert.assertTrue(
	            response.getBody()
	                    .asString()
	                    .contains("available"));
	}

}
