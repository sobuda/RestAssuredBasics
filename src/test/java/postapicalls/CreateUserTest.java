package postapicalls;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.*;

public class CreateUserTest {

	//1. Create User 
	//2. Get the created user with ID
	
	public String createName() {
		Faker faker = new Faker();

		String name = faker.name().fullName();
		return name;
	}
	
	@Test
	public void createUserandAssertWithGet() throws IOException {
		
		RestAssured.baseURI =  "https://gorest.co.in";
		
		String name = createName();
		String email = name.replaceAll("\\s+", "")+ "@apiautomation.com";
//		
//		System.out.println(name);
//		System.out.println(email);
		
		String rawJson = new String(Files.readAllBytes(Paths.get("./src/test/resources/jsons/user.json")));
		String updatedJson = rawJson.replace("{{name}}", name);
			   updatedJson = updatedJson.replace("{{emailID}}", email);
		
		Integer userID=given().log().all()
			.header("Authorization","Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
			.contentType(ContentType.JSON)
			.body(updatedJson)
			.when()
				.post("/public/v2/users")
				.then().log().all()
				.assertThat()
				.statusCode(201)
				.extract()
				.path("id");
		
		System.out.println(userID);
		
		//2. Get A user
		
		given().log().all()
		.header("Authorization","Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
		.when()
		.get("/public/v2/users/"+userID)
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.body("id", equalTo(userID));
		
		
		
	}
}
