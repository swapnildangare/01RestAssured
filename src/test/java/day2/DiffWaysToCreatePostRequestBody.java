package day2;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import org.testng.annotations.Test;

import org.json.JSONObject;

import java.io.File;
import java.io.FileReader;
import org.json.JSONObject;
import org.json.JSONTokener;

public class DiffWaysToCreatePostRequestBody {
	
//	1) Post request body using HashMap

	//@Test(priority=1)
	public void testPostUsingHashmap() {
	    HashMap<String, Object> data = new HashMap<>();
	    
	    data.put("name", "Scott");
	    data.put("location", "France");
	    data.put("phone", "123456");
	    
	    // Handling arrays inside a JSON payload
	    String courseArr[] = {"C", "C++"};
	    data.put("courses", courseArr);

	    given()
	        .contentType("application/json")
	        .body(data)
	    .when()
	        .post("http://localhost:3000/students")
	    .then()
	        .statusCode(201)
	        .body("name", equalTo("Scott"))
	        .body("location", equalTo("France"))
	        .body("phone", equalTo("123456"))
	        .body("courses[0]", equalTo("C"))
	        .body("courses[1]", equalTo("C++"))
	        .header("Content-Type", "application/json; charset=utf-8")
	        .log().all();
	}
	
//	2) Post request body using JSON object

	//@Test(priority=1)
	public void testPostUsingJsonLibrary() {
		
	    JSONObject data = new JSONObject();
	    
	    data.put("name", "Scott");
	    data.put("location", "France");
	    data.put("phone", "123456");
	    
	    String coursesArr[] = {"C", "C++"};
	    data.put("courses", coursesArr);

	    given()
	        .contentType("application/json")
	        .body(data.toString()) // Crucial step for org.json
	    .when()
	        .post("http://localhost:3000/students")
	    .then()
	        .statusCode(201)
	        .body("name", equalTo("Scott"))
	        .body("location", equalTo("France"))
	        .body("courses[0]", equalTo("C"))
	        .log().all();
	}
	
//	3) Post request body using POJO class
	
	//@Test(priority=1)
	public void testPostUsingPojo() {
	    Pojo_PostRequest data = new Pojo_PostRequest();
	    
	    data.setName("Scott");
	    data.setLocation("France");
	    data.setPhone("123456");
	    
	    String coursesArr[] = {"C", "C++"};
	    data.setCourses(coursesArr);

	    given()
	        .contentType("application/json")
	        .body(data) // Passed straight into body
	    .when()
	        .post("http://localhost:3000/students")
	    .then()
	        .statusCode(201)
	        .body("name", equalTo("Scott"))
	        .log().all();
	}
	

    @Test(priority=1)
	public void testPostUsingExternalJsonFile() throws Exception {
	    // '.' fetches the root project path seamlessly if you relocate the project framework later
	    File f = new File("./body.json"); 
	    FileReader fr = new FileReader(f);
	    
	    JSONTokener jt = new JSONTokener(fr);
	    JSONObject data = new JSONObject(jt);

	    given()
	        .contentType("application/json")
	        .body(data.toString())
	    .when()
	        .post("http://localhost:3000/students")
	    .then()
	        .statusCode(201)
	        .body("name", equalTo("Scott"))
	        .log().all();
	}
	
	
	@Test(priority=2)
	public void testDelete() {
	    given()
	    .when()
	        .delete("http://localhost:3000/students/4") // Replace '4' with dynamically generated runtime ID values 
	    .then()
	        .statusCode(200);
	}
}
