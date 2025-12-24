package week3.day1;

//import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import org.hamcrest.Matchers;
import io.restassured.http.ContentType;

public class RetrieveARecordUsingPathVariable_2 {

	public static void main(String[] args) {

//		HowToSetPathParameter - session 5 video : at 47 mins
		
	given()
		.log().all()
		
//		Request header endpoint url
		
		.baseUri("https://dev200304.service-now.com")
		.basePath("api/now/table")
		
		
//		headers
		
//		.header("key","value")
//		.header("Accept","application/json")
		.header("Content-Type","application/json")
//		.accept(enum methods)
		.accept(ContentType.JSON)
		
//		authorization
		
		.auth()
//		.basic("username","password")
		.basic("admin","djMPOch*25A^") 
		
//		path parameter
//		.pathParam("key", "value")
		
		.pathParam("tableName", "incident")
		.pathParam("sysID","ff4c21c4735123002728660c4cf6a758")
		
		
//		http request method
		
		
	.when()
//		when path parameter is provided as key-value pair then we can send them as variable in http request call by providing 
//		the same "key" in between curly braces {key} as variable 
//		there should not be any spelling mistake for the variable it should be exactly same as "key"
		.get("/{tableName}/{sysID}")
		
//		watched session 5 video - 1 hour - need to continue after that
		
		
//		response header
		
	.then()
		.log().all()
		
//		assertion
		
		.assertThat()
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
