package session_5;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;

public class Get_all_Hardware_Category_using_QueryParameter {

	public static void main(String[] args) {

String baseURI = "https://dev230932.service-now.com";
String basePath = "/api/now/table/";
String table_Name = "incident";
String category = "Software";
		
		RestAssured
		.given()
		.log().all()
		.baseUri(baseURI)
		.basePath(basePath)
		.contentType(ContentType.JSON)
//		the below statement returns response in xml format when accept header is set as "application/xml"
//		.accept("application/xml")
		.accept("application/json")
		.auth()
		.basic("admin", "ZB^rjmGvW9%6")
		.pathParam("tableName", table_Name)
//		to filter based on some condition few records from the table - we use query parameter (queryParam)
//		to extract one single record from the table - we use path parameter (pathParam)
		.queryParam("category", category)
		.when()
//		same name provided in the path parameter should be called inside get call as {tableName} , {sys_id}
//		if we call with wrong string we will throw error {sysID} , {table_Name}
		.get("/{tableName}")
		.then()
		.log().all()
		.assertThat()
//		validates response status code is successful - 200
		.statusCode(200)
		.statusLine(Matchers.containsString("OK"))
		.statusLine(Matchers.equalTo("HTTP/1.1 200 OK"))  
		.header("Content-Type", Matchers.containsString("/json"))
		.header("Content-Type", Matchers.equalTo("application/json;charset=UTF-8"))
//		3000L refers to the response should be received less that 3 seconds
		.time(Matchers.lessThan(3000L)); 
		
	}

}
