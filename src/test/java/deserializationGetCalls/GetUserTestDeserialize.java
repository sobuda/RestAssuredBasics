package deserializationGetCalls;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetUserTestDeserialize {

	@Test
	public void getSingleUserTest() {

		RestAssured.baseURI = "https://gorest.co.in";
		
		Response response = given()
				.header("Authorization", "Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9").when()
				.get("/public/v2/users/8729428");
		
		response.prettyPrint();

		ObjectMapper mapper = new ObjectMapper();

		try {
			User userRes = mapper.readValue(response.getBody().asString(), User.class);
			System.out.println(userRes);

			Assert.assertEquals(userRes.getId(), 8729428);
			Assert.assertEquals(userRes.getName(), "Annette Effertz");
			Assert.assertEquals(userRes.getEmail(), "AnnetteEffertz@apiautomation.com");
			Assert.assertEquals(userRes.getGender(), "female");
			Assert.assertEquals(userRes.getStatus(), "active");

		} catch (JsonMappingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
