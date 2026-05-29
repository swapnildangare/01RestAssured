package day5;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import org.testng.annotations.Test;

public class FileUploadAndDownload {

    @Test(priority = 1)
    public void singleFileUpload() {
        // Prerequisites: Pointing to the local file
        File myFile = new File("C:\\automation_practice\\test1.txt");

        given()
            // key "file" matches the form-data parameter required by the API backend
            .multiPart("file", myFile)
            .contentType("multipart/form-data")
        .when()
            .post("http://localhost:8080/uploadFile")
        .then()
            .statusCode(200)
            .body("fileName", equalTo("test1.txt"))
            .log().all();
    }

    @Test(priority = 2)
    public void multipleFilesUpload() {
        // Prerequisites: Pointing to both local files
        File myFile1 = new File("C:\\automation_practice\\test1.txt");
        File myFile2 = new File("C:\\automation_practice\\test2.txt");

        given()
            // Backend endpoint expects a plural key identifier like "files"
            .multiPart("files", myFile1)
            .multiPart("files", myFile2)
            .contentType("multipart/form-data")
        .when()
            .post("http://localhost:8080/uploadMultipleFiles")
        .then()
            .statusCode(200)
            // The response for multiple files is returned inside a JSON Array
            .body("[0].fileName", equalTo("test1.txt"))
            .body("[1].fileName", equalTo("test2.txt"))
            .log().all();
    }

    @Test(priority = 3)
    public void fileDownload() {
        // Validating the file retrieval stream
        given()
        .when()
            .get("http://localhost:8080/downloadFile/test1.txt")
        .then()
            .statusCode(200)
            // Logs the plain body text contained directly inside the text file
            .log().body(); 
    }
}
