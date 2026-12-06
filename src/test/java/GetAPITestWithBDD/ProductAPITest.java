package GetAPITestWithBDD;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.util.List;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ProductAPITest {

	@BeforeMethod
	public void setup() {
		RestAssured.baseURI = "https://fakestoreapi.com";
	}
	@Test
	public void getProductsTest() {
		
		
		Response response = given()
								.when()
									.get("/products");
		
		System.out.println(response.statusCode());
		
		response.prettyPrint();
		
		JsonPath js = response.jsonPath();
		
		List<Integer> productIDs = js.getList("id");
		System.out.println(productIDs);
		
		List<Double> pricelist = js.getList("price");
		System.out.println(pricelist);
		
		List<Double> rateList = js.getList("rating.rate");
		System.out.println(rateList);
		
		List<Integer> countList = js.getList("rating.count");
		System.out.println(countList);
		
		List<Object> rating= js.getList("rating");
		System.out.println(rating);
		
		int id;
		int count;
		Object price;
		Object rate;
		for(int i=0; i<productIDs.size();i++) {
			id = productIDs.get(i);
			price = pricelist.get(i);
			rate = rateList.get(i);
			count = countList.get(i);
			System.out.println("ID: "+id + " Price: "+price+" Rate: "+rate+" Count: "+count);
		}
	}
	
	@Test
	public void getProductCountTest() {
		
		given().log().all()
			.when()
				.get("/products")
					.then().log().all()
						.assertThat()
							.statusCode(200)
								.and()
									.body("$.size()", equalTo(20));
		//counts from the start of array when we use $.size()
	
}
}
