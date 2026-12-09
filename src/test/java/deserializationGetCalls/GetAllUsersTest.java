package deserializationGetCalls;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

import org.testng.Assert;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetAllUsersTest {

	@Test
	public void getAllUsersTest() {

		RestAssured.baseURI = "https://gorest.co.in";

		Response response = given()
				.header("Authorization", "Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9").when()
				.get("/public/v2/users");

		response.prettyPrint();

		ObjectMapper mapper = new ObjectMapper();

		try {
			User[] userRes = mapper.readValue(response.getBody().asString(), User[].class);

			for (User user : userRes) {
				System.out.println("ID: " + user.getId());
				System.out.println("Name: " + user.getName());
				System.out.println("Email: " + user.getEmail());
				System.out.println("gender: " + user.getGender());
				System.out.println("status: " + user.getStatus());
				System.out.println();
			}

		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
