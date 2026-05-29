package day1;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;

import org.testng.annotations.Test;

public class HTTPRequests {
	
	int id; // Global variable to chain the created ID
	
	@Test
	void getUser() {
		
	    given()
	    .when()
	        .get("https://reqres.in/api/users?page=2")
	    .then()
	        .statusCode(200)
	        .body("page", equalTo(2))
	        .log().all(); // Prints response to console
	}
	
	@Test(priority=1)
	void createUser() {
	    HashMap<String, String> data = new HashMap<>();
	    data.put("name", "John");
	    data.put("job", "Trainer");

	    id = given()
	        .contentType("application/json")
	        .body(data)
	    .when()
	        .post("https://reqres.in/api/users")
	        .jsonPath().getInt("id"); // Captures the dynamic ID
	    
//	    .then()
//	     .statusCode(201)
//	     .log().all();
	}

	@Test(priority=2, dependsOnMethods={"createUser"})
	void updateUser() {
	    HashMap<String, String> data = new HashMap<>();
	    data.put("name", "John");
	    data.put("job", "Manager"); // Updated data

	    given()
	        .contentType("application/json")
	        .body(data)
	    .when()
	        .put("https://reqres.in/api/users/" + id) // Appends captured ID
	    .then()
	        .statusCode(200)
	        .log().all();
	}
	
	@Test(priority=4)
	void deleteUser()
	{
		given()
		.when()
		    .delete("https://reqres.in/api/users/" + id)
		.then()
		    .statusCode(204)
		    .log().all();
		
	}

}
