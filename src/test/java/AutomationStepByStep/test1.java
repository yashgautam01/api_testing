package AutomationStepByStep;

import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;

import org.testng.annotations.Test;


import io.restassured.RestAssured;
import io.restassured.response.Response;


public class test1 {
	@Test
	public void getuser() {
	Response res = RestAssured.get("https://reqres.in/api");
	System.out.println(res.getStatusCode()+ "  <--");
	int statuscode= res.getStatusCode();
	Assert.assertEquals(statuscode,200);
	
	}
	@Test
	public void getuser2() {

		given()
		.get("https://reqres.in/api/users?page=2")
		.then()
			.statusCode(200)
			.body("data[1].id",equalTo(8))
			.log().all();
		
	}
	

}
