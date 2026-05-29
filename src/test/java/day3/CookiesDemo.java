package day3;

import org.testng.annotations.Test;
import io.restassured.response.Response;
import java.util.Map;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class CookiesDemo {

    // Priority 1: Direct Cookie Validation (Will typically fail due to dynamic values)
    @Test(priority = 1)
    void testCookies() {
        given()
        .when()
            .get("https://www.google.com")
        .then()
            .cookie("AEC", "AJKiYcHX...") // Explicit check
            .log().all();
    }

    // Priority 2: Extracting single and all cookie information programmatically
    @Test(priority = 2)
    void getCookiesInfo() {
        
        Response res = given()
        .when()
            .get("https://www.google.com");
            
        // Get single cookie value
        String cookie_value = res.getCookie("AEC");
        System.out.println("The value of cookie is ===> " + cookie_value);
        
        // Get all cookies info
        Map<String, String> cookies_values = res.getCookies();
        
        // Loop through hashmap keys to print name and value pairs
        for (String k : cookies_values.keySet()) {
            String cookie_val = res.getCookie(k);
            System.out.println(k + "       " + cookie_val);
        }
    }
}
