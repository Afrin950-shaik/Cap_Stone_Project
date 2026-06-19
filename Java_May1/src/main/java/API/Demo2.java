package API;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class Demo2 {

    @Test
    public void createUser() {
        
        String requestBody = "{ \"title\": \"Test\", \"body\": \"API\", \"userId\": 1 }";
        
        given()
        .relaxedHTTPSValidation()
            .header("Content-Type", "application/json")
            .body(requestBody)
        
        .when()
            .post("https://jsonplaceholder.typicode.com/posts")
        
        .then()
            .statusCode(201)
            .log().all();
    }
}