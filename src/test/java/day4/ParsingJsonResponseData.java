package day4;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ParsingJsonResponseData {

    
	
	//@Test
    public void testJsonResponseInline() {
        
        given()
            .contentType("application/json") // Note: avoid passing ContentType.JSON as a raw quoted string [00:50:36]
        .when()
            .get("http://localhost:3000/store")
        .then()
            .statusCode(200)
            .header("Content-Type", "application/json; charset=utf-8")
            .body("book[3].title", equalTo("The Lord of the Rings")); // Rigid JSON Path approach [00:11:21]  /// use json path finder
    }
    
    
}
