package GetAPITestWithBDD;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasItem;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetUserPostWithPathParam {

	@BeforeTest
	public void setup() {
		RestAssured.baseURI = "https://gorest.co.in";
		
	}
	
	@Test
	public void getUserWithQuery() {
		
		
		given().log().all()
			.header("Authorization","Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
				.pathParam("userID", 8721959)
					.when()
						.get("/public/v2/users/{userID}/posts")
							.then().log().all()
								.assertThat()
									.statusCode(200)
										.and()
											.body("title", hasItem("Argentum astrum ciminatio aliqua averto argentum."));
	}	
	
	@DataProvider
	public Object[][] getUserData() {
		return new Object[][] {
			{"8721959","Argentum astrum ciminatio aliqua averto argentum."},
			{"8721960","Creo aperio contra creator complectus cum commemoro comitatus."},
			{"8724237","Cognomen ab adsidue claro clibanus confugo cunctatio."},
		};
	}
	
	@Test(dataProvider = "getUserData")
	public void getUserWithQueryDataProvider(String userID, String title) {
		
		
		given().log().all()
			.header("Authorization","Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
				.pathParam("userID",userID)
					.when()
						.get("/public/v2/users/{userID}/posts")
							.then().log().all()
								.assertThat()
									.statusCode(200)
										.and()
											.body("title", hasItem(title));
	}	
	
	@Test
	public void getUserDataWithPathParamHashMap() {
		RestAssured.baseURI = "https://reqres.in";
		Map<String,String> pathParam = new HashMap<String,String>();
		
		pathParam.put("path1", "api");
		pathParam.put("path2", "users");
		
		given().log().all()
			.pathParams(pathParam)
				.queryParam("page", 2)
					.when()
						.get("/{path1}/{path2}")
							.then().log().all()
								.assertThat()
									.statusCode(200);
	}
	
}
