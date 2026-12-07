package pojoclasspackage;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class CreateUserWithLombokPojoTest {

	public String createName() {
		Faker faker = new Faker();

		String name = faker.name().fullName();
		return name;
	}

	@Test
	public void addUserTest() {

		RestAssured.baseURI = "https://gorest.co.in";
		String name = createName();
		String email = name.replaceAll("\\s+", "") + "@apiautomation.com";
		
		UserLombok user = new UserLombok(name, email, "male", "active");
		
		System.out.println(user);
		
		Integer userID = 
				given().log().all()
					.header("Authorization", "Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
						.contentType(ContentType.JSON)
						.body(user)
						.when()
						.post("/public/v2/users")
						.then().log().all()
							.assertThat().statusCode(201).extract().path("id");

		System.out.println(userID);

		// 2. Get A user

		given().log().all().header("Authorization", "Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
				.when().get("/public/v2/users/" + userID).then().log().all().assertThat().statusCode(200)
				.body("id", equalTo(userID));

		
		
	}
	
	@Test
	public void addUserTestLombokBulder() {

		RestAssured.baseURI = "https://gorest.co.in";
		
		
		String name = createName();
		String email = name.replaceAll("\\s+", "") + "@apiautomation.com";
		
		UserLombok user =new UserLombok.UserLombokBuilder()
		.name(name)
		.email(email)
		.gender("female")
		.status("inactive")
		.build();
		
		
		System.out.println(user);
		
		Integer userID = 
				given().log().all()
					.header("Authorization", "Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
						.contentType(ContentType.JSON)
						.body(user)
						.when()
						.post("/public/v2/users")
						.then().log().all()
							.assertThat().statusCode(201).extract().path("id");

		System.out.println(userID);

		// 2. Get A user

		given().log().all().header("Authorization", "Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
				.when().get("/public/v2/users/" + userID).then().log().all().assertThat().statusCode(200)
				.body("id", equalTo(userID));

		
		
	}

	
	@Test
	public void addUserTestLombokGetterTest() {

		RestAssured.baseURI = "https://gorest.co.in";
		
		
		String name = createName();
		String email = name.replaceAll("\\s+", "") + "@apiautomation.com";
		
		UserLombok user =new UserLombok.UserLombokBuilder()
		.name(name)
		.email(email)
		.gender("female")
		.status("inactive")
		.build();
		
		
		System.out.println(user);
		
		Response response = 
				given().log().all()
					.header("Authorization", "Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
						.contentType(ContentType.JSON)
						.body(user)
						.when()
						.post("/public/v2/users");

		JsonPath js = response.jsonPath();     
		
		Assert.assertEquals(js.getString("name"), user.getName());
		Assert.assertEquals(js.getString("email"),user.getEmail());
		Assert.assertEquals(js.getString("gender"), user.getGender());
		Assert.assertEquals(js.getString("status"), user.getStatus());
		
		Assert.assertNotNull(js.getString("id"));
		

		
		
	}


}
