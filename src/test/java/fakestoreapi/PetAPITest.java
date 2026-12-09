package fakestoreapi;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;

import fakestoreapi.Pet.Tag;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PetAPITest {
	
	@Test
	public void createPetTest() {
	
	RestAssured.baseURI = "https://petstore3.swagger.io";
	
	
	
	Pet.Category category = new Pet.Category(1, "GS");
	
	List<String> photoUrls = Arrays.asList("https://dogimages.com","https://cutedogs.com");
	
	Pet.Tag tag1 = new Pet.Tag(1, "tag3");
	Pet.Tag tag2 = new Pet.Tag(2, "tag5");
	
	List<Tag> tags = Arrays.asList(tag1,tag2);
	
	
	
	Pet pet = new Pet(0,category, "Bhyra", photoUrls, tags, "available");
	

	Response response = given().log().all()
	.header("accept","application/json")
	.contentType(ContentType.JSON)
	.body(pet)
	.when()
	.post("/api/v3/pet")
	;
	
	response.prettyPrint();
	
	}
	
	@Test
	public void createPetTestWithBuilder() {
	
	RestAssured.baseURI = "https://petstore3.swagger.io";
	
	Pet.Category category = new Pet.Category.CategoryBuilder()
								.id(401)
								.name("Cats").build();
	
	Tag tag1 = new Tag.TagBuilder().id(3).name("Diamond").build();
	Tag tag2 = new Tag.TagBuilder().id(7).name("Gold").build();
	
	List<Tag> tag = Arrays.asList(tag1,tag2);
	
	List<String> photoUrls = Arrays.asList("https://www.cutecats.com","https://www.cuteKittens.com");

	Pet pet = new Pet.PetBuilder()
			.id(67).category(category)
			.name("Tom").photoUrls(photoUrls)
			.tags(tag).status("available")
			.build();
	
	Response response = given().log().all()
	.header("accept","application/json")
	.contentType(ContentType.JSON)
	.body(pet)
	.when()
	.post("/api/v3/pet")
	;
	
	response.prettyPrint();
	
	}


}
