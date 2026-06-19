package restAssured;
 
import org.testng.annotations.Test;
 
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;
 
public class GetBookDetails {
	
	@Test (enabled=true)
	public void iterateHeaders()
	{
		RestAssured.baseURI="https://demoqa.com/BookStore/v1/Books";
		RestAssured.useRelaxedHTTPSValidation();

		RequestSpecification httpRequest = RestAssured.given();
		Response response = httpRequest.get("");
		Headers allHeaders = response.headers();
		//All the header information
		for(Header header: allHeaders)
		{
			System.out.println("Key: "+header.getName()+" Value: "+header.getValue());
		}
	}
	
	@Test (enabled=true)
	public void getBooksDetails()
	{
		RestAssured.baseURI="https://demoqa.com/BookStore/v1/Books";
		RestAssured.useRelaxedHTTPSValidation();
		RequestSpecification httpRequest = RestAssured.given();
		Response response = httpRequest.request(Method.GET);
		int code = response.getStatusCode();
		System.out.println("Response code: "+code);
		System.out.println("Response Status: "+ response.getStatusLine());
		
		//Validation Assert to check the status
		Assert.assertEquals(code, 200);
		System.out.println("Status code is matching");
	}

}
 
 
