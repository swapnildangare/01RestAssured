package day6;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.module.jsv.JsonSchemaValidator;

public class JsonSchemaValidations {

    @Test
    public void jsonSchemaValidation() {
        
        given()
        
        .when()
            .get("http://localhost:3000/store") // URL of your running JSON server/API
            
        .then()
            .assertThat()
            .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("storeJsonSchema.json"));
    }
}
