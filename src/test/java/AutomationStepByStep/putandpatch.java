package AutomationStepByStep;

import org.json.simple.JSONObject;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItems;

import java.util.HashMap;

import org.json.simple.JSONObject;



import org.testng.annotations.Test;

import groovy.util.logging.Log;
import io.restassured.http.ContentType;

public class putandpatch {
	@Test(priority=1)
	void put() {
		JSONObject obj = new JSONObject();
		obj.put("id",0);
		obj.put("username", "yash");
		given()
			.header("Content-type","application/json")
			.contentType(ContentType.JSON).accept(ContentType.JSON)
			.body(obj)
		.when()
			.put("https://petstore.swagger.io/v2/user/YASH")
		.then()
			.statusCode(200)
			.log().all();
		
	}
	@Test(priority=2)
	void patch() {
		JSONObject obj = new JSONObject();
		obj.put("firstname", "1111");
		obj.put("lastname", "1111");
		given()
			.header("Content-Type","application/json")
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(obj)
		.when()
			.put("https://fakerestapi.azurewebsites.net/api/v1/Authors/34")
		.then()
			.statusCode(200)
			.log().all();
			
	}
	@Test(priority=3)
	void delete() {
		
		when()
		.delete("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/33")
		.then()
		.statusCode(200)
		.log().all();
	}

}
