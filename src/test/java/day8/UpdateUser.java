package day8;

import org.testng.ITestContext;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.json.JSONObject;
import com.github.javafaker.Faker;

public class UpdateUser {

    @Test
    public void test_updateUser(ITestContext context) {
        
        Faker faker = new Faker();
        
        JSONObject data = new JSONObject();
        data.put("name", faker.name().fullName());
        data.put("email", faker.internet().emailAddress());
        data.put("status", "active"); // Updating status to active
        data.put("gender", "male");
        
        String bearerToken = "YOUR_OWN_TOKEN_HERE";
        
        // 1. Retrieve the shared ID
        int id = (Integer) context.getSuite().getAttribute("user_id");
        
        // 2. Execute PUT request
        given()
            .headers("Authorization", "Bearer " + bearerToken)
            .contentType("application/json")
            .pathParam("id", id)
            .body(data.toString())
        .when()
            .put("https://gorest.co.in/public/v2/users/{id}")
        .then()
            .statusCode(200)
            .log().all();
    }
}
