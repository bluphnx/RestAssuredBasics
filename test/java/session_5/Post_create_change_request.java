package session_5;

import static io.restassured.RestAssured.*;

import java.io.File;

import org.hamcrest.Matchers;

import io.restassured.RestAssured;
import io.restassured.response.*;
import io.restassured.http.ContentType;

public class Post_create_change_request {

	static String requestBody_String = """
			{
			"description":"Arrow",
			"short_description":"Felicity Smoke",
			"category":"Software"
			}
			""";
	static File requestBody_file = new File("src\\test\\resources\\servicenow\\create_incident.json");

	public static void main(String[] args) {

//		String tableName = "incident";

		// baseURI and authentication setup
		RestAssured.baseURI = "https://dev230932.service-now.com";
		RestAssured.basePath = "/api/now/table/";
		RestAssured.authentication = basic("admin", "ZB^rjmGvW9%6");

		create_change_request_object(requestBody_String);
		create_change_request(requestBody_file);
	}

	public static void create_change_request(String requestBody) {

		Response response = given().contentType(ContentType.JSON).when().body(requestBody).post("/change_request");

//		System.out.println("Status Code: " + response.getStatusCode());
//		System.out.println("Status Line: " + response.body().asString());

	}

	public static void create_change_request(File requestBody) {

		Response response = given().contentType(ContentType.JSON).when().body(requestBody).post("/change_request");

//		System.out.println("Status Code: " + response.getStatusLine());
//		String categoryString = response.body("request.category",Matchers.containsStringIgnoringCase("software");
//		String category = response.body().jsonPath().getString("request.category");
//		System.out.println("Status Line: " + category);

	}

	public static void create_change_request_object(Object requestBody) {

		if (requestBody instanceof String) {
			System.out.println("Request Body is of type String");
			Response response = given().contentType(ContentType.JSON).when().body(requestBody).post("/change_request");

//			System.out.println("Status Code: " + response.getStatusCode());
//			System.out.println("Status Line: " + response.body().asString());
		} else if (requestBody instanceof File) {
			System.out.println("Request Body is of type File");
			Response response = given().contentType(ContentType.JSON).when().body(requestBody).post("/change_request");

//			System.out.println("Status Code: " + response.getStatusCode());
//			System.out.println("Status Line: " + response.body().asString());
		} else {
			System.out.println("Request Body is of unknown type");
			Response response = given().contentType(ContentType.JSON).when().body(requestBody).post("/change_request");

//			System.out.println("Status Code: " + response.getStatusCode());
//			System.out.println("Status Line: " + response.body().asString());
		}

	}

}
