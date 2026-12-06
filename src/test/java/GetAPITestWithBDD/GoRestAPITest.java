package GetAPITestWithBDD;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;

//import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GoRestAPITest {
	
	@BeforeMethod
	public void setup() {
		RestAssured.baseURI = "https://gorest.co.in";
	}

	@Test
	public void getSingleUserTest() {
		
		Response response = given()
			.header("Authorization","Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
				.when()
					.get("/public/v2/users/8724385");
		
		System.out.println(response.statusCode());
		System.out.println(response.statusLine());
		
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.statusLine().contains("200 OK"));
		
		response.prettyPrint();
		
		JsonPath js = response.jsonPath();
		int userID = js.getInt("id");
		System.out.println(userID);
		
		Assert.assertEquals(userID, 8724385);
		
		String name = js.get("name");
		System.out.println(name);
		Assert.assertEquals(name, "Divya");
			
	}
	
	@Test
	public void getUsersIDNamesTest() {
		
		Response response = given()
			.header("Authorization","Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
				.when()
					.get("/public/v2/users");
		
		System.out.println(response.statusCode());
		System.out.println(response.statusLine());
		
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.statusLine().contains("200 OK"));
		
		response.prettyPrint();
		
		JsonPath js = response.jsonPath();
		
		List<Integer> userIDs = js.getList("id");
		System.out.println(userIDs);
		
		List<String> names = js.getList("name");
		System.out.println(names);
			
	}
	@Test(priority=2)
	public void getAllUsersTest() {
		
		given().log().all()
			.header("Authorization","Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
				.when()
					.get("/public/v2/users")
						.then().log().all()
							.assertThat()
								.statusCode(200)
								.and()
									.contentType(ContentType.JSON);
		
	}
	
//	@Test(priority =2)
//	public void getContactsAuthErrorTest() {
//		given().log().all()
//		.header("Authorization","Bearer StillWater")
//			.when()
//				.get("/contacts")
//					.then().log().all()
//						.assertThat()
//							.statusCode(401)
//							.and()
//							.statusLine("HTTP/1.1 401 Unauthorized");
//							
//	}
	
	@Test(priority =2)
	public void getUsersAuthErrorTest() {
		
		String err = given().log().all()
			.header("Authorization","Bearer Invalid")
			.when()
				.get("/public/v2/users")
					.then()
						.extract()
							.path("message");
		
		System.out.println(err);
		Assert.assertEquals(err,"Invalid token");		
							
	}
	
	
	@Test(priority=2)
	public void getAllUsersTestUsingTokenasQueryParam() {
		
		given().log().all()
			//.header("Authorization","Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
			.queryParam("access-token", "gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
				.when()
					.get("/public/v2/users")
						.then().log().all()
							.assertThat()
								.statusCode(200)
								.and()
									.contentType(ContentType.JSON);
		
	}
	
}


