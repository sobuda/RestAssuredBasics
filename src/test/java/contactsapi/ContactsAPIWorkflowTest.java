package contactsapi;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class ContactsAPIWorkflowTest {

	String tokenID;
	String userID;
	Faker faker = new Faker();

	ContactsLombok user;

	public String firstName() {
		String firstName = faker.name().firstName();
		return firstName;
	}

	public String lastName() {
		String lastName = faker.name().lastName();
		return lastName;

	}

	public String birthDate() {
		Date birthDate = faker.date().birthday();
		SimpleDateFormat sdf = new SimpleDateFormat("YYYY-MM-dd");
		String birthday = sdf.format(birthDate);
		return birthday;
	}

	public String email() {
		return faker.internet().emailAddress();
	}

	public String phone() {
//		return faker.phoneNumber().cellPhone();
		return "0899675432";
	}

	public String street1() {
		return faker.address().streetAddress();
	}

	public String street2() {
		return faker.address().buildingNumber();
	}

	public String city() {
		return faker.address().city();
	}

	public String state() {
		return faker.address().state();
	}

	public String postalCode() {
		return faker.address().zipCode();
	}

	public String country() {
		return faker.address().country();
	}

	@BeforeMethod
	public void setup() {
		userID = addContact();
	}

	@Test
	private String addContact() {
		// TODO Auto-generated method stub
		user = new ContactsLombok.ContactsLombokBuilder().firstName(firstName()).lastName(lastName())
				.birthdate(birthDate()).email(email()).phone(phone()).street1(street1()).street2(street2()).city(city())
				.stateProvince(state()).postalCode(postalCode()).country(country()).build();

		userID = given().log().all().header("Authorization", "Bearer " + tokenID).contentType(ContentType.JSON)
				.body(user).when().post("/contacts").then().log().all().assertThat().statusCode(201).and().extract()
				.path("_id");

		System.out.println("UserID: " + userID);
		return userID;
	}

	@BeforeTest
	public void getToken() {
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";

		Credentials login = new Credentials("sowmyadibdalli@gmail.com", "Pistol1!");

		tokenID = given().log().all().contentType(ContentType.JSON).body(login).when().post("/users/login").then().log()
				.all().assertThat().statusCode(200).and().extract().path("token");

		System.out.println("TokenID: " + tokenID);
	}

	@Test
	public void contactsWorkFlowTest() {

		// 1.Get COntact By ID
		given().log().all().header("Authorization", "Bearer " + tokenID).pathParam("id", userID).when()
				.get("/contacts/{id}").then().log().all().assertThat().statusCode(200).and()
				.body("_id", equalTo(userID));

		// 2. Update Contact

		user.setCity("Davangere");
		user.setStateProvince("Kildare");

		given().log().all().header("Authorization", "Bearer " + tokenID).pathParam("id", userID)
				.contentType("application/json; charset=utf-8").body(user).when().put("/contacts/{id}").then().log()
				.all().assertThat().statusCode(200).and().body("city", equalTo(user.getCity())).and()
				.body("stateProvince", equalTo(user.getStateProvince()));

		// 3. Delete Contact
		given().log().all().header("Authorization", "Bearer " + tokenID).pathParam("id", userID).when()
				.delete("/contacts/{id}").then().log().all().assertThat().statusCode(200);

		// 4. LogOut
		given().log().all().header("Authorization", "Bearer " + tokenID).when().post("/users/logout").then().log().all()
				.assertThat().statusCode(200);

	}

}
