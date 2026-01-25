package session_6;

import org.hamcrest.Matchers;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class GivenWhenThen_pojo_serialization {
	
	static CreateIncidentPojo requestBody_pojo_Object = new CreateIncidentPojo();

	public static void main(String[] args) {

		// given --> it is used to provide pre-conditions for the API call like
		//				baseuri, basepath, header, authentication, path parameter, query parameter			
		// when --> it is used to perform the HTTP request and send the 'Request Body'
		//				get, post, delete, put, patch and body
		// then ---> it is provided to assert the response received from the server
		//				using assertthat -> statuscode, statusline, body contents
		
		
		requestBody_pojo_Object.setCategory("Hardware");
		requestBody_pojo_Object.setDescription("Pojo serialization");
		requestBody_pojo_Object.setShort_description("created using pojo serialization");
		
		RestAssured.given()
						.log().all()
						.baseUri("https://dev230932.service-now.com")
						.basePath("/api/now/table")
						.auth()
						.basic("admin", "ZB^rjmGvW9%6")
						.contentType(ContentType.JSON)
//						.pathParam("tableName", "incident")
					.when()
					.body(requestBody_pojo_Object)  // <-- need to add gson depencdency in pom.xml file to work properly
						.post("/incident")
					.then()
					.log().all()
					.assertThat()
					.statusCode(201)
					.statusLine(Matchers.containsString("Created"))
					;
		
//			System.out.println(requestBody_pojo_Object.toString());			
		
		
		
		
	}

}
