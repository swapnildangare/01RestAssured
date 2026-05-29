package day3;



import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class PathAndQueryParameters {
	
	//  https://reqres.in/api/users?page=2&id=5

    @Test
    void testQueryAndPathParams() {
        
        given()
            .pathParam("mypath", "users") // Path parameter (variable)
            .queryParam("page", 2)        // Query parameter (filter)
            .queryParam("id", 5)          // Query parameter (filter)
        .when()
            .get("https://reqres.in/api/{mypath}") // Query params attach automatically
        .then()
            .statusCode(200)
            .log().all();
    }
}
