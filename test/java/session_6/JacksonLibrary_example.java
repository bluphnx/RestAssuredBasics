package session_6;

import org.hamcrest.Matchers;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class JacksonLibrary_example {

	static CreateIncidentPojo requestBody_pojo_Object = new CreateIncidentPojo();

	public static void main(String[] args) {

			
//		requestBody_pojo_Object.setCategory("Hardware"); // <-- if we don't provide value to category using 
		// jackson databind library in pom.xml file then it will assign 
		// null value to string variable, 
		// 0 to integer variable and 
		// false to boolean variable
		// instead if we use gson library in pom.xml file for serialization then the variable will be skipped and
		// the variable won't be sent as part of requestbody
		
		// why we use gson library instead of jackson library?
		// because if any default value being assigned to particular variable by the server, in that case,
		// we don't want that variable assigned null value if we use jackson library. 
		// so to avoid that we use gson library . hence if we want a value to be assigned to a variable
		// then we will explicitly provide using setters method else
		// the variable will be skipped and default value will be assigned to that variable
		// the default value details will be provided in the api documentation or requirement document
		
		
		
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
