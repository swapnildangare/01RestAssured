package day6;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.matcher.RestAssuredMatchers;

public class xmlSchemaValidation {

    @Test
    public void xmlSchemaValidation() {
        
        given()
        
        .when()
            .get("http://restapi.adequateshop.com/api/Traveler") // Example Traveler API URL
            
        .then()
            .assertThat()
            .body(RestAssuredMatchers.matchesXsdInClasspath("traveler.xsd"));
    }
}
