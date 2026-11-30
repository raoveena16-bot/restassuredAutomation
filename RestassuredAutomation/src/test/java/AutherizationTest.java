import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.authentication.PreemptiveBasicAuthScheme;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AutherizationTest {
	
	@Test
	
	public void testAutherization() {
		
		//Specify the base URL to the RESTful web service
		RestAssured.baseURI = "https://httpbin.org/basic-auth/user/passwd";
		
		//Basic authentication and setting the username and password
		 Response response =
		            RestAssured.given()
		                    .auth()
		                    .preemptive()
		                    .basic("user", "passwd")
		            .when()
		                    .get("https://httpbin.org/basic-auth/user/passwd");
		 
		 
            
		    System.out.println("Response Body = "
		            + response.getBody().asPrettyString());

		    System.out.println("Status Code = "
		            + response.getStatusCode());

		    Assert.assertEquals(response.getStatusCode(), 200);
	
		
	}

}
