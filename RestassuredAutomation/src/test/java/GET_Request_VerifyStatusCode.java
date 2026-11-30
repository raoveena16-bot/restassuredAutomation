import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

public class GET_Request_VerifyStatusCode {
	
	
	@Test
	void getPetDetails() {
		
	given()

	.when()
		.get("https://petstore.swagger.io/v2/store/inventory")

	.then()
		.statusCode(200);
	   
		
		
	}

}
