package day4;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class ParsingJsonResponseBodyData {

    @Test(priority = 1)
    public void testJsonResponseBodyData() {
        
        // 1. Capture the entire response in a variable [00:18:19]
        Response res = 
            given()
                .contentType("application/json")
            .when()
                .get("http://localhost:3000/store");

        // 2. Perform basic assertions on the Response object [00:19:27]
        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.header("Content-Type"), "application/json; charset=utf-8");

        // 3. Extract a single field using standard jsonPath syntax [00:22:49]
        String bookName = res.jsonPath().get("book[3].title").toString();
        Assert.assertEquals(bookName, "The Lord of the Rings");
        
        

        // 4. Convert response to a JSONObject for advanced traversing [00:35:15]
        JSONObject jo = new JSONObject(res.asString());
        
        // --- VALIDATION A: Search for an element regardless of order --- [00:55:00]
        boolean bookStatus = false;
        
        for (int i = 0; i < jo.getJSONArray("book").length(); i++) {
            // Traverse array elements step-by-step [00:39:47]
            String title = jo.getJSONArray("book").getJSONObject(i).get("title").toString();
            
            if (title.equals("The Lord of the Rings")) {
                bookStatus = true;
                break; // Stop loop once target is found [00:56:46]
            }
        }
        
        Assert.assertEquals(bookStatus, true); // Fails if book isn't in payload [00:58:28]

        // --- VALIDATION B: Calculate mathematical totals --- [01:01:23]
        double totalPrice = 0;
        
        for (int i = 0; i < jo.getJSONArray("book").length(); i++) {
            // Capture raw field string and parse it to a double [01:04:25]
            String priceStr = jo.getJSONArray("book").getJSONObject(i).get("price").toString();
            totalPrice = totalPrice + Double.parseDouble(priceStr);
        }
        
        System.out.println("Total price of books: " + totalPrice);
        Assert.assertEquals(totalPrice, 526.0); // Replace with your exact expected total [01:05:34]
    }
}
