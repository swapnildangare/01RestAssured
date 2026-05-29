package day3;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class LoggingDemo {

    @Test(priority = 1)
    void testLogs() {
        given()
        .when()
            .get("https://reqres.in/api/users?page=2")
        .then()
            // Switch between these methods to alter your console outputs:
            .log().all();      // Logs everything (Body, headers, cookies, status)
            // .log().body();     // Logs only the JSON/HTML response body
            // .log().cookies();  // Logs only cookie pairings
            // .log().headers();  // Logs only header pairings
    }
}