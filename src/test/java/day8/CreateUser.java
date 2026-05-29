package day8;

import org.testng.ITestContext;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.json.JSONObject;
import com.github.javafaker.Faker;

public class CreateUser {

    @Test
    public void test_createUser(ITestContext context) {
        
        // 1. Generate dynamic data using Faker
        Faker faker = new Faker();
        
        JSONObject data = new JSONObject();
        data.put("name", faker.name().fullName());
        data.put("gender", "male"); // Hardcoded for this scenario
        data.put("email", faker.internet().emailAddress());
        data.put("status", "inactive");
        
        String bearerToken = "YOUR_OWN_TOKEN_HERE"; // Substitute with your valid GoRest token

        // 2. Execute POST request and extract the ID directly
        int id = given()
            .headers("Authorization", "Bearer " + bearerToken)
            .contentType("application/json")
            .body(data.toString())
        .when()
            .post("https://gorest.co.in/public/v2/users")
        .then()
            .extract().jsonPath().getInt("id");
            
        System.out.println("Generated ID is: " + id);
        
        // 3. Share the ID at the Suite Level context
        context.getSuite().setAttribute("user_id", id);
    }
}