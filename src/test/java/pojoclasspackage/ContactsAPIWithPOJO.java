package pojoclasspackage;

import static io.restassured.RestAssured.given;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class ContactsAPIWithPOJO {
		
	Faker faker = new Faker();
		@BeforeMethod
		public void setup() {
			RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
		}

			public String createEmail() {
			
	
			String name = faker.name().fullName();
			String firstName = faker.name().firstName();
			String lastName = faker.name().lastName();
	
			String streetAddress = faker.address().streetAddress();
			
			return name+"@apiautomation.com";
		}
			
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
				return faker.phoneNumber().cellPhone();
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
		
					
			
			@Test
			public void createNewContactWithLombok() {
				

				ContactsLmbk contacts = new ContactsLmbk.ContactsLmbkBuilder()
						.firstName(firstName())
						.lastName(lastName())
						.birthdate(birthDate())
						.email(email())
						.phone(phone())
						.street1(street1())
						.street2(street2())
						.city(city())
						.stateProvince(state())
						.postalCode(postalCode())
						.country(country())
						.build();
				
				System.out.println(contacts);
				given().log().all()
				.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OWU4OTViN2Q0MGZjYTAwMTU4MjE5YzgiLCJpYXQiOjE3OTY2NDIyNDh9.QQhmhBWjoMqRemcTtpgrkvVq8X1cGY6vQ0y_GNnPGCM")
				.contentType(ContentType.JSON)
				.body(contacts)
					.when()
						.post("/contacts")
					.then().log().all()
					.assertThat()
					.statusCode(201);
					
				
			}
			
			
		@Test
		public void getContactsAPITest() {
			
			given().log().all()
				.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OWU4OTViN2Q0MGZjYTAwMTU4MjE5YzgiLCJpYXQiOjE3OTY2NDIyNDh9.QQhmhBWjoMqRemcTtpgrkvVq8X1cGY6vQ0y_GNnPGCM")
					.when()
						.get("/contacts")
							.then().log().all()
								.assertThat()
									.statusCode(200)
									.and()
										.contentType(ContentType.JSON);
			
		}
	
}
