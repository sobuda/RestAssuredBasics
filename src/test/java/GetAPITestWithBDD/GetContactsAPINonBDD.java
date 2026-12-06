package GetAPITestWithBDD;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetContactsAPINonBDD {

	@Test
	public void getCOntactsTest() {

		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";

		RequestSpecification request = RestAssured.given();
		request.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OWU4OTViN2Q0MGZjYTAwMTU4MjE5YzgiLCJpYXQiOjE3OTY1NTQ4NjF9.4_Wf0mwSGlP2-bHxGlpKi_TFDl0XE-ojto1c1WO94Do");
		
		Response response = request.get("/contacts");
		
		
		response.prettyPrint();
		System.out.println(response.statusCode());
		System.out.println(response.statusLine());
		
//		System.out.println(response.headers());
		
		System.out.println(response.header("content-type"));
		
		Headers headers = response.headers();
		
		List<Header> headersList = headers.asList();
		
		System.out.println(headersList.size());
		
		for(Header e: headersList) {
			System.out.println(e.getName() +": "+e.getValue());
		}

	}
}
