package pojoclasspackage;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateUserWithPOJOTest {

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

		User user = new User(name, email, "female", "active");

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
	
	

}
