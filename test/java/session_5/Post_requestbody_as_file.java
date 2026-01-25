package session_5;

import static io.restassured.RestAssured.*;
import java.io.File;

import org.hamcrest.Matchers;

public class Post_requestbody_as_file {

	static File requestBody = new File("src\\test\\resources\\servicenow\\create_incident.json");
	
	public static void main(String[] args) {
		
		String baseURI = "https://dev230932.service-now.com";
		String basePath = "/api/now/table/";
		String tableName = "incident";

		given()
		.baseUri(baseURI)
		.basePath(basePath)
		.contentType("application/json")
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
		.body("result.short_description", Matchers.equalTo("body sent as file"))
		.body("result.category", Matchers.equalTo("software"))
		.body("result.description", Matchers.equalTo("Arrow"))
		; 
	}

}
