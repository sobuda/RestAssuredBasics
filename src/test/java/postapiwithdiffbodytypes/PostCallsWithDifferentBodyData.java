package postapiwithdiffbodytypes;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;


public class PostCallsWithDifferentBodyData {
	
	@Test
	
	public void postBodyDataAsText() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		String payload = "Hi, This is Human here";
		
		given()
			.contentType(ContentType.TEXT)
			.body(payload)
			.when()
			.post("/post")
			.then().log().all()
			.assertThat()
			.statusCode(200);
	}
	
	@Test
	public void postBodyWithXMLTest() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		String payload = "<dependency>\n"
				+ "   	 	<groupId>io.rest-assured</groupId>\n"
				+ "    	<artifactId>rest-assured</artifactId>\n"
				+ "    	<version>7.0.0</version>\n"
				+ "</dependency>";
		
		given()
			.contentType("application/xml;charset=utf-8")
			.body(payload)
			.when()
			.post("/post")
			.then().log().all()
			.assertThat()
			.statusCode(200);
	}
	
	
	@Test
	
	public void postBodyWithJavaScriptTest() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		String payload ="for (let i = 0; i < 5; i++) {\n"
				+ "  text += \"The number is \" + i + \"<br>\";\n"
				+ "}";
		
		given()
		.contentType(ContentType.JSON)
		.body(payload)
		.when()
		.post("/post")
		.then().log().all()
		.assertThat()
		.statusCode(200);
		
	}
	
	
@Test
	
	public void postBodyWithHTMLTest() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		String payload ="<button class=\"mytestbtn\">Green Button</button>";
		
		given()
		.contentType(ContentType.HTML)
		.body(payload)
		.when()
		.post("/post")
		.then().log().all()
		.assertThat()
		.statusCode(200);
		
	}
	
@Test

public void postBodyWithMultiPartTest() {
	
	RestAssured.baseURI = "https://postman-echo.com";
	
	
	given().log().all()
	.contentType(ContentType.MULTIPART)
	.multiPart("BC",new File("/Users/sowmyabudal/Downloads/BC.pdf"))
	.multiPart("name","Vedaa")
	.when()
	.post("/post")
	.then().log().all()
	.assertThat()
	.statusCode(200);
	
}
	
@Test
public void postBodyWithPDFTest() {
	
	RestAssured.baseURI = "https://postman-echo.com";
	
	given().log().all()
		.contentType("application/pdf")
		.body(new File("/Users/sowmyabudal/Downloads/BC.pdf"))
		.when()
		.post("/post")
		.then().log().all()
		.assertThat()
		.statusCode(200);
}


@Test
public void postBodyWithImageTest() {

RestAssured.baseURI = "https://postman-echo.com";

given().log().all()
	.contentType("image/*")
	.body(new File("/Users/sowmyabudal/Desktop/Screenshot123.png"))
	.when()
	.post("/post")
	.then().log().all()
	.assertThat()
	.statusCode(200);
}

@Test

public void postBodyWithMultifilesTest() {
	
	RestAssured.baseURI = "https://postman-echo.com";
	
	
	given().log().all()
	.contentType(ContentType.MULTIPART)
	.multiPart("photo",new File("/Users/sowmyabudal/Desktop/Screenshot123.png"))
	.multiPart("name","Vedaa")
	.when()
	.post("/post")
	.then().log().all()
	.assertThat()
	.statusCode(200);
	
}

}
