package fakestoreapi;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import fakestoreapi.Users.Address;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class FakeUserTest {
	
	@Test
	public void createFakeUserTest() {
		RestAssured.baseURI = "https://fakestoreapi.com";
		
		Address.Geolocation geolocation = new Address.Geolocation("-37.891", "81.1496");
		
		Address address = new Address(geolocation, "Bangalore", "4 Main", 1234, "456110");
		
		Users.Name name = new Users.Name("Kris", "Wallace");
		
		Users fakeuser = new Users(address, 4567, "kriswall@gmail.com", "KrisWall", "Kris@123!", name, "945678321", 0);
		
	int userId = given().log().all()
			.contentType(ContentType.JSON)
			.body(fakeuser)
			.when().log().all()
			.post("/users").then()
			.extract().path("id");
		
		
		
		System.out.println("userID: "+userId);
		
	}
	
	@Test
	public void createFakeUserTestWithBulder() {
		RestAssured.baseURI = "https://fakestoreapi.com";
		
		Address.Geolocation geolocation = new Address.Geolocation.GeolocationBuilder().lat("-37.891").longitude("81.1496").build();
		
		Address address =  new Address.AddressBuilder().geolocation(geolocation).city("Delhi").number(3490).street("Wall St").zipcode("577009").build();
		
		Users.Name name = new Users.Name.NameBuilder().firstname("Alice").lastname("Wonder").build();
		
		Users fakeuser = new Users.UsersBuilder().address(address).id(2345).email("alicewonder@fake.com").name(name).password("secret!234")
		.username("AliceWD").phone("945678321").__v(0).build();
		
	int userId = given().log().all()
			.contentType(ContentType.JSON)
			.body(fakeuser)
			.when().log().all()
			.post("/users").then()
			.extract().path("id");
		
		
		
		System.out.println("userID: "+userId);
		
	}

}
