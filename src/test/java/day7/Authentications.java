package day7;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Authentications {

    @Test(priority = 1)
    void testBasicAuthentication() {
        given()
            .auth().basic("postman", "password")
        .when()
            .get("https://postman-echo.com/basic-auth")
        .then()
            .statusCode(200)
            .body("authenticated", equalTo(true))
            .log().all();
    }

    @Test(priority = 2)
    void testDigestAuthentication() {
        given()
            .auth().digest("postman", "password")
        .when()
            .get("https://postman-echo.com/basic-auth") // Uses same demo URL supporting multiple auths
        .then()
            .statusCode(200)
            .body("authenticated", equalTo(true))
            .log().all();
    }

    @Test(priority = 3)
    void testPreemptiveAuthentication() {
        given()
            .auth().preemptive().basic("postman", "password")
        .when()
            .get("https://postman-echo.com/basic-auth")
        .then()
            .statusCode(200)
            .body("authenticated", equalTo(true))
            .log().all();
    }

    @Test(priority = 4)
    void testBearerTokenAuthentication() {
        // Token typically generated from GitHub developer settings
        String bearerToken = "ghp_yourActualGitHubTokenGoesHere"; 

        given()
            .header("Authorization", "Bearer " + bearerToken)
        .when()
            .get("https://api.github.com/user/repos")
        .then()
            .statusCode(200)
            .log().all();
    }

    @Test
    void testOAuth1Authentication() {
        // Provided as syntax reference since mock endpoints are hard to sustain
        given()
            .auth().oauth("consumerKey", "consumerSecret", "accessToken", "tokenSecret")
        .when()
            .get("https://api.example.com/endpoint")
        .then()
            .statusCode(200)
            .log().all();
    }

    @Test
    void testOAuth2Authentication() {
        String oauth2Token = "ghp_yourActualOAuth2TokenHere";

        given()
            .auth().oauth2(oauth2Token)
        .when()
            .get("https://api.github.com/user/repos")
        .then()
            .statusCode(200)
            .log().all();
    }

    // Method 1: Direct URL execution for API Key Authentication
    @Test
    void testApiKeyAuthenticationMethod1() {
        given()
            .queryParam("appid", "fe9af1259741344da40d77564d325623") // Sample OpenWeatherMap Key
        .when()
            .get("https://api.openweathermap.org/data/2.5/forecast/daily?q=Delhi&units=metric&cnt=7")
        .then()
            .statusCode(200)
            .log().all();
    }

    // Method 2: Separating path and query parameters explicitly
    @Test
    void testApiKeyAuthenticationMethod2() {
        given()
            .pathParam("myPath", "data/2.5/forecast/daily")
            .queryParam("appid", "fe9af1259741344da40d77564d325623")
            .queryParam("q", "Delhi")
            .queryParam("units", "metric")
            .queryParam("cnt", "7")
        .when()
            .get("https://api.openweathermap.org/{myPath}") // Path referenced in brackets, query params append automatically
        .then()
            .statusCode(200)
            .log().all();
    }
}