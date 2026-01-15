package restassured;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Simpletest {
	
	@Test
	public void restTest() {
		
		Response response=(Response) RestAssured
				.given()
				.when()
				.get("https://gorest.co.in/public/v2/users")
				.then()
				.statusCode(200)
				.extract()
				.body();
		
		System.out.println("status code - "+response.statusCode());
		System.out.println("status code - "+response.getBody());
		System.out.println("status code - "+response.contentType());
		
	}

}
