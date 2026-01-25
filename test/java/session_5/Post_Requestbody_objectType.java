package session_5;

import static io.restassured.RestAssured.*;

import java.io.File;

import io.restassured.response.Response;

public class Post_Requestbody_objectType {

	static String baseURI = "https://dev230932.service-now.com";
	static String basePath = "/api/now/table/";
	static String tableName = "incident";

	static String requestBody_string = """
			{
			"description":"Arrow",
			"short_description":"Felicity Smoke",
			"category":"Software"
			}
			""";
	static File requestBody_file = new File("src\\test\\resources\\servicenow\\create_incident.json");

	public static void main(String[] args) {

		Requestbody_obj(requestBody_string);
		System.out.println("-------------------------------------");
		Requestbody_obj(requestBody_file); // error

	}

	public static void Requestbody_obj(Object requestbody) {

		if (requestbody instanceof String) {

			Response_call(requestbody);

		} else if (requestbody instanceof File) {

			Response_call(requestbody);

		}

	}

	public static void Response_call(Object requestbody) {
		
		Response res = given()
				.baseUri(baseURI)
				.basePath(basePath)
				.contentType("application/json")
				.accept("application/json")
				.auth()
				.basic("admin", "ZB^rjmGvW9%6")
				.pathParam("tableName", tableName)
				.when()
				.body(requestbody)
				.post("{tableName}")
				;
		
		System.out.println(res.asPrettyString());
	}

}
