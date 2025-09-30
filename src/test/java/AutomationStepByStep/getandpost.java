package AutomationStepByStep;


import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItems;

import java.util.HashMap;

import org.json.simple.JSONObject;



import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class getandpost {
	
	@Test
	void get() {
		// baseURI = "https://reqres.in/api/users?page=2";
		given()
		.get("https://reqres.in/api/users?page=2")
		.then()
		.statusCode(200) 
		.body("data[4].first_name",equalTo("George"))
		.body("data.first_name", hasItems("George","Rachel"));
		
		
	}
	@Test
	void post() {
		/*
		 * HashMap<String , Object> map = new HashMap<>(); map.put("name","user1");
		 * map.put("job","teacher"); System.out.println(map); JSONObject req = new
		 * JSONObject(map); System.out.print(req.toString());
		 * 
		 */
		

JSONObject req = new JSONObject();
        req.put("userid", "user");
        req.put("id", "teacher");

        // Send POST request
        given()
            .header("Content-Type", "application/json")
            .contentType(ContentType.JSON)
            .accept(ContentType.JSON)
            .body(req.toJSONString())
        .when()
            .post("https://jsonplaceholder.typicode.com/posts")
		  .then()
		  	.statusCode(201)
		  	.log().all();
		 
		
		
	}

}