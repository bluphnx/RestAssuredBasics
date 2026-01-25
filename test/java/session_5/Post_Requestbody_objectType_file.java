package session_5;

import static io.restassured.RestAssured.*;
import java.io.IOException; import java.nio.charset.StandardCharsets; import java.nio.file.Files; import java.nio.file.Paths;

//import java.io.File;

import io.restassured.response.Response;

public class Post_Requestbody_objectType_file {

	static String baseURI = "https://dev230932.service-now.com";
	static String basePath = "/api/now/table/";
//	static String tableName = "incident";

//	static File requestBody_file = new File("src\\test\\resources\\servicenow\\create_incident.json");

	public static void main(String[] args) throws IOException {

		String requestBody = new String( // <----
	            Files.readAllBytes(Paths.get("src\\test\\resources\\servicenow\\create_incident.json")),
	            StandardCharsets.UTF_8);
		
		Requestbody_obj(requestBody);

	}

	public static void Requestbody_obj(Object requestbody) {

		if (requestbody instanceof String) { // <---- 

			Response res = given()
					.baseUri(baseURI)
					.basePath(basePath)
					.contentType("application/json")
					.accept("application/json")
					.auth()
					.basic("admin", "ZB^rjmGvW9%6")
					.pathParam("tableName", "change_request")
					.when()
					.body(requestbody) // <----
					.post("/{tableName}")
					;
			
			System.out.println(res.asPrettyString());

		}

	}

}
