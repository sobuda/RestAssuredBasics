package deserializationGetCalls;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetContactsAPITest {
	
	@Test

	public void getContactsDeserialize() {
		
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
		
		Response response = 
							given().log().all()
								.header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OWU4OTViN2Q0MGZjYTAwMTU4MjE5YzgiLCJpYXQiOjE3OTY3MzU2NDN9.MjFjUv-_MIRiuE-BlRF-Uu__S8qUdAprwtxeV2FylCw")
								.when().get("/contacts/6adb388378b8470015f597d4");
		
		response.prettyPrint();
		
		ObjectMapper mapper = new ObjectMapper();
		
//		User userRes = mapper.readValue(response.getBody().asString(), User.class);
		
		try {
			
			ContactsLombok contactsRes = mapper.readValue(response.getBody().asString(), ContactsLombok.class);
			
			Assert.assertEquals(contactsRes.getFirstName(), "Cypress")	;
			Assert.assertEquals(contactsRes.get_id(),"6adb388378b8470015f597d4" );
			
			System.out.println(contactsRes);
			
		} catch (JsonMappingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
