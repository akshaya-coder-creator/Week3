package testNG_Concepts;
import io.restassured.RestAssured;

import org.testng.annotations.Test;

public class Deleteproduct {

	    @Test
	    public void deletePet() {

	        RestAssured.given()

	        // HTTP method
	        .when()
	            .delete("https://petstore.swagger.io/v2/pet/9223372036854775807")

	        // Response
	        .then()
	            .statusCode(200)
	            .log().all();
	    }
	}


