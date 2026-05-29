package day8;

import org.testng.ITestContext;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class DeleteUser {

    @Test
    public void test_deleteUser(ITestContext context) {
        
        String bearerToken = "YOUR_OWN_TOKEN_HERE";
        
        // 1. Retrieve the shared ID
        int id = (Integer) context.getSuite().getAttribute("user_id");
        
        // 2. Execute DELETE request and assert 204 response code
        given()
            .headers("Authorization", "Bearer " + bearerToken)
            .pathParam("id", id)
        .when()
            .delete("https://gorest.co.in/public/v2/users/{id}")
        .then()
            .statusCode(204)
            .log().all();
    }
}