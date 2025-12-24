package week3.day1;

//import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
//import org.hamcrest.Matcher;
import org.hamcrest.Matchers;

import io.restassured.http.ContentType;

public class MyFirstRestAssuredProgram_1 {

	public static void main(String[] args) {

		// we create new object (driver) of a class to access all methods of that particular class 
		//  like ChromeDriver class
		// Webdriver driver = new ChromeDriver();
		
		// whenever we use static keyword for a method or variable we can call them directly
		// in our program without creating any object to that class. 
		
		
		// why there is a red lot under given() method?
		// because given() is a static method of RestAssured class
		// 
		
		// what is wrong below code
		// 
		// RestAssured.given()
		//		.baseURI("https://dev200304.service-now.com")
		//
		//		.basePath("api/now/tabl")
		//		.auth()
		//		.basic("admin","djMPOch*25A^")
		//		.when()
		//		.get("/incident")
		//		.then()
		//		.assertThat()
		//		.statusCode(200)
		//		;
		// Answer: we have to import the static method given() from RestAssured class
		// so that we can call it directly without using RestAssured.given()
		// how to import static method?
		// we have to use import static statement to import static methods
		// import static io.restassured.RestAssured.*;
		// * means all static methods of RestAssured class
		// now we can call given() method directly
		// without using RestAssured.given()
		// final code is below
		// RestAssured is a class which has all static methods to perform REST API testing
		// given(), when(), then() etc are static methods of RestAssured class
		// we can call them directly after importing static methods of RestAssured class
		// we can also call them using RestAssured.given() etc
		
		
		given().log().all()
		.baseUri("https://dev200304.service-now.com")
		.basePath("api/now/table")

		.header("Content-Type","application/json")
// accept can be provided as both ways like mentioned below
		.accept(ContentType.JSON)
//		.header("Accept","application/json")
		.auth()
		.basic("admin","djMPOch*25A^")
		.when()
		.get("/incident")
		.then().log().all()
		.assertThat()
// Different type of assertions 
		.statusCode(200)
//		.statusCode(201)
//		.statusLine(Matchers.containsString("OsK"))
		.statusLine(Matchers.containsString("OK"))
//		.statusLine(Matchers.contains("s"))
		.statusLine(Matchers.equalTo("HTTP/1.1 200 OK"))
//		.statusLine(Matchers.equalTo("OK"))
		.header("Content-Type", "application/json;charset=UTF-8")
		.header("Content-Type", Matchers.containsString("json"))
//		.header("Content-Type", "aapplication/json;charet=UTF-8")
		;		
	}

}
