package restAssured;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class Get_ReqRes {

    @Test
    public void getUser() {

        RestAssured.baseURI = "https://reqres.in";

        RestAssured.useRelaxedHTTPSValidation();

        given()
            .header("x-api-key", "pub_53243d3a37ffeaed5bd384472dffb92c1ff06db53c92800a67f4066ad3f57f42")  
        .when()
            .get("/api/users?page=2")
        .then()
            .statusCode(200);
    }
}