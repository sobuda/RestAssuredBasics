package postapicalls;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;


public class CreateUserAPITest {
	
//	public String createEmail() {
//		Faker faker = new Faker();
//
//		String name = faker.name().fullName();
//		String firstName = faker.name().firstName();
//		String lastName = faker.name().lastName();
//
//		String streetAddress = faker.address().streetAddress();
//		
//		return name+"@apiautomation.com";
//	}
	
	public String createName() {
		Faker faker = new Faker();

		String name = faker.name().fullName();
		return name;
	}

	@Test
	public void createUserWithJsonString() {
		
		RestAssured.baseURI =  "https://gorest.co.in";
		
		System.out.println(System.currentTimeMillis());
		
		String name = createName();
		String email = name.replaceAll("\\s+", "")+ "@apiautomation.com";
		
		System.out.println(name);
		System.out.println(email);
		
		given()
			.header("Authorization","Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
			.contentType(ContentType.JSON)
			.body("{\n"
					+ "    \"name\": \""+name+"\",\n"
					+ "    \"email\": \""+email+"\",\n"
					+ "    \"gender\": \"male\",\n"
					+ "    \"status\": \"active\"\n"
					+ "}")
			.when()
				.post("/public/v2/users")
				.then().log().all()
				.assertThat()
				.statusCode(201);
		
	}
	
	@Test
	public void createUserWithJsonFile() {
		
		RestAssured.baseURI =  "https://gorest.co.in";
		
//		String name = createName();
//		String email = name.replaceAll("\\s+", "")+ "@apiautomation.com";
//		
//		System.out.println(name);
//		System.out.println(email);
		
		given().log().all()
			.header("Authorization","Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
			.contentType(ContentType.JSON)
			.body(new File("./src/test/resources/jsons/user.json"))
			.when()
				.post("/public/v2/users")
				.then().log().all()
				.assertThat()
				.statusCode(201);
		
	}
	
	@Test
	public void createUserWithJsonFileWithStringReplace() throws IOException {
		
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
		
	}
	
}
