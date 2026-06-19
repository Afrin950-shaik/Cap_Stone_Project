package restAssured;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;


public class BookStore {

	@Test
	public void verifyStatusCode() {
		RestAssured.baseURI="https://jsonplaceholder.typicode.com";
		RestAssured.useRelaxedHTTPSValidation();
		RequestSpecification httpRequest = RestAssured.given();
		Response response = httpRequest.request(Method.GET);
		int code = response.getStatusCode();
		Assert.assertEquals(code,200);
		System.out.println("Status code is: "+code);
	}
	@Test
	public void PrintDetails() {
		RestAssured.baseURI="https://jsonplaceholder.typicode.com";
		RestAssured.useRelaxedHTTPSValidation();
		RequestSpecification httpRequest=RestAssured.given();
		Response response=httpRequest.get("/posts/1");
		int userId=response.jsonPath().get("userId");
		String title=response.jsonPath().get("title");
		String body=response.jsonPath().get("body");
		System.out.println("UserId: "+userId);
        System.out.println("Title: "+title);
        System.out.println("Body: "+body);
	}
	
		
	}
	
