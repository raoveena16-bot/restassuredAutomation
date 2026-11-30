import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GET_Request_VerifyHeaders {
	
	@Test
	void getPetDetails() {
		
		//Specify the base URL to the RESTful web service 
		  given()

		    .when()
		        .get("https://petstore.swagger.io/v2/store/inventory")

		    .then()
		        .statusCode(200)
		        .header("Content-Type", "application/json")
		        .header("Transfer-Encoding", "chunked");
		
	
		
		
	}

}
