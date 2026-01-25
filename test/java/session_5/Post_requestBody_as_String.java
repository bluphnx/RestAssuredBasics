package session_5;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;

public class Post_requestBody_as_String {

//	static String requestBody = "{\"short_description\":\"Oliver Queen\",\"category\":\"Software\",\"description\":\"created for Arrow series\"}";

	
	public static void main(String[] args) {	

String baseURI = "https://dev230932.service-now.com";
String basePath = "/api/now/table/";
String tableName = "incident";

String requestBody = """
		{
		"description":"Arrow",
		"short_description":"Felicity Smoke",
		"category":"Software"
		}
		""";
//	if static keyword is given for a variable, then we can call it from outside the main function
// if not then the body should be initialized inside main() method
		RestAssured
		.given()
//		.log().all()
		.baseUri(baseURI)
		.basePath(basePath)
		.contentType(ContentType.JSON)
//		the below statement returns response in xml format when accept header is set as "application/xml"
//		.accept("application/xml")
		.accept("application/json")
		.auth()
		.basic("admin", "ZB^rjmGvW9%6")
		.pathParam("tableName", tableName)
		.when()
		.body(requestBody)
		.post("{tableName}")
		.then()
		.log().all()
		.assertThat()
//		validates response status code is successful - 200
		.statusCode(201)
		.statusLine(Matchers.containsString("Created"))
		.statusLine(Matchers.equalTo("HTTP/1.1 201 Created"))  
		.header("Content-Type", Matchers.containsString("/json"))
		.header("Content-Type", Matchers.equalTo("application/json;charset=UTF-8"))
		.body("result.short_description", Matchers.equalTo("Felicity Smoke"))
		.body("result.category", Matchers.equalTo("software"))
		.body("result.description", Matchers.equalTo("Arrow"))
		; 
		
//		7f55c4ea836672107247c9e0deaad30d
		
	}

}
