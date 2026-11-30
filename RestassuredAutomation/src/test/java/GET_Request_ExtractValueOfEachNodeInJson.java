import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GET_Request_ExtractValueOfEachNodeInJson {
	
	@Test
	public void validatePetDetails() {

		//Specify the base URL to the RESTful web service and send the GET request
	    Response response = RestAssured
	            .given()
	            .get("https://petstore.swagger.io/v2/pet/1");

	    JsonPath js = response.jsonPath();

	    System.out.println("ID = " + js.getInt("id"));
	    System.out.println("Name = " + js.getString("name"));
	    System.out.println("Tags = " + js.getString("tags"));
	    System.out.println("Status = " + js.getString("status"));
	   

	    Assert.assertEquals(js.getInt("id"), 1);
	}
		
	
	}


