package GetAPITestWithBDD;

import static io.restassured.RestAssured.given;

import org.testng.annotations.BeforeMethod;

//import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class ContactsAPIsTest {
	
	@BeforeMethod
	public void setup() {
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
	}

	@Test(priority=1)
	public void getContactsAPITest() {
		
		given().log().all()
			.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OWU4OTViN2Q0MGZjYTAwMTU4MjE5YzgiLCJpYXQiOjE3OTYyNTYzODB9.9gprtjUxVWsr8SIh2PF3VeNUgNk1lZPFJgP-m26-6qY")
				.when()
					.get("/contacts")
						.then().log().all()
							.assertThat()
								.statusCode(200)
								.and()
									.contentType(ContentType.JSON);
		
	}
	
	@Test(priority =2)
	public void getContactsAuthErrorTest() {
		given().log().all()
		.header("Authorization","Bearer StillWater")
			.when()
				.get("/contacts")
					.then().log().all()
						.assertThat()
							.statusCode(401)
							.and()
							.statusLine("HTTP/1.1 401 Unauthorized");
							
	}
	
	@Test(priority =3)
	public void getContactsAuthErrorBodyTest() {
		
		String err = given().log().all()
			.header("Authorization","Bearer Invalid")
			.when()
				.get("/contacts")
					.then()
						.extract()
							.path("error");
		
		System.out.println(err);
						
							
	}
	
}
