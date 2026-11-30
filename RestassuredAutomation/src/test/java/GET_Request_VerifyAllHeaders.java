import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GET_Request_VerifyAllHeaders {
	@Test
	void getPetDetails() {
		
		 given()

		    .when()
		        .get("https://petstore.swagger.io/v2/store/inventory")

		    .then()
		        .log().all()
		        .statusCode(200);
}
}
