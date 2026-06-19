package API;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class Demo {

    @Test
    public void getUsers() {
        
        given().relaxedHTTPSValidation()
        
        .when()
            .get("https://jsonplaceholder.typicode.com/users")
        
        .then()
            .statusCode(200)
            .log().all();
    }
}