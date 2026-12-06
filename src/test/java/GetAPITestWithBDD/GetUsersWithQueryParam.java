package GetAPITestWithBDD;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class GetUsersWithQueryParam {
	
	@BeforeTest
	public void setup() {
		RestAssured.baseURI = "https://gorest.co.in";
		
	}
	
	@Test
	public void getUserWithQuery() {
		given().log().all()
			.header("Authorization","Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
				.when()
					.queryParam("name","Priya")
						.queryParam("status", "active")
							.get("/public/v2/users")
								.then().log().all()
									.assertThat()
										.statusCode(200)
											.and()
												.contentType(ContentType.JSON);
	}
	
	@Test
	public void getUserWithQueryHashMap() {
		
		Map<String,String> userQueryMap = new HashMap<String,String>();
		userQueryMap.put("name", "Priya");
		userQueryMap.put("status","active");
		userQueryMap.put("gender", "male");
		
		given().log().all()
			.header("Authorization","Bearer gorest_z4GXC6p3YR8HUWQYJG8VQA3QxCynzkKyquhEnsoHmFS3D0nW9")
				.when()
					.queryParams(userQueryMap)
							.get("/public/v2/users")
								.then().log().all()
									.assertThat()
										.statusCode(200)
											.and()
												.contentType(ContentType.JSON);
	}

}
