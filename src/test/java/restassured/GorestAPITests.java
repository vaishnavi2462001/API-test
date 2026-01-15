package restassured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.hasProperty;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.emptyArray;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.HashMap;
import java.util.Map;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GorestAPITests {
	private static final String base_url = "https://gorest.co.in/public/v2";
	private static final String auth_token = "49a6b74e61ff3636a64485e373faecaeafe74390eb009b85d139f63a1e0a4b30";

	private static int createUserId;
	private static String createUserName;

	@BeforeClass
	public void setup() {
		RestAssured.baseURI = base_url;
	}

	@Test(priority=1)
	public void GetAllUsers() {

		Response response = (Response) RestAssured
				.given()
				.header("Authorization","Bearer "+ auth_token)
				.when()
				.get("/users")
				.then()
				.statusCode(200)
				.contentType(ContentType.JSON)
				.body("$", not(emptyArray()))
				.log().all()
		        .extract().response();
	}
	
	
	@Test(priority=2)
	public void CreateUser() {
		Map<String,Object>data=new HashMap<>();
		data.put("name", "Febraury");
		data.put("email", "feb@gmail.com");
		data.put("gender", "male");
		data.put("status", "active");
		
		Response response = (Response) RestAssured
				.given()
				.header("Authorization","Bearer "+ auth_token)
				.contentType(ContentType.JSON)
				.body(data)
				.when()
				.post("/users")
				.then()
				.statusCode(201)
				.contentType(ContentType.JSON)
				.body("name", equalTo("Febraury"))
				.body("email", notNullValue())
				.body("id", notNullValue())
				.log().all()
				.extract().response();
		createUserId=response.jsonPath().getInt("id");
		createUserName=response.jsonPath().getString("name");
		System.out.println("created New User with ID -----"+createUserId);
	
	}
	
	@Test(dependsOnMethods = "CreateUser")
	public void getUserByName() {
		Response response = (Response) RestAssured
				.given()
				.header("Authorization","Bearer "+ auth_token)
				.when()
				.get("/users?name="+createUserName)
				.then()
				.statusCode(200)
				.contentType(ContentType.JSON)
				.body("$", hasItem(hasProperty("id", equalTo(createUserId))))
				.log().all();
		    
		        
	}
	

}

