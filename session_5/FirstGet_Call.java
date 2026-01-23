package session_5;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;

public class FirstGet_Call {

	public static void main(String[] args) {

String baseURI = "https://dev230932.service-now.com";
String basePath = "/api/now/table/";
//String tableName = "incident";
		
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
//		.pathParam("tableName", tableName)
		.when()
		.get("/incident")
		.then()
		.log().all()
		.assertThat()
//		validates response status code is successful - 200
		.statusCode(200)
		.statusLine(Matchers.containsString("OK"))
		.statusLine(Matchers.equalTo("HTTP/1.1 200 OK"))  
		.header("Content-Type", Matchers.containsString("/json"))
		.header("Content-Type", Matchers.equalTo("application/json;charset=UTF-8")); 
		
	}

}
