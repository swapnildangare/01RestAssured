package day8;

import org.testng.ITestContext;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class GetUser {

    @Test
    public void test_getUser(ITestContext context) {
        
        String bearerToken = "YOUR_OWN_TOKEN_HERE";
        
        // 1. Pull the ID variable from the Suite context
        int id = (Integer) context.getSuite().getAttribute("user_id");
        
        // 2. Pass the ID as a path parameter to the GET request
        given()
            .headers("Authorization", "Bearer " + bearerToken)
            .pathParam("id", id)
        .when()
            .get("https://gorest.co.in/public/v2/users/{id}")
        .then()
            .statusCode(200)
            .log().all();
    }
}
