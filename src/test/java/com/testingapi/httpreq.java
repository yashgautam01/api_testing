package com.testingapi;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;

import org.testng.annotations.Test;

public class httpreq {
    int id;

    @Test
    void getuser() {
        given()
        .when()
            .get("https://reqres.in/api/users?page=2")
        .then()
            .statusCode(200)
            .body("page", equalTo(2))
            .log().all();
    }

    @Test 
    void createUser() {
        HashMap<String, String> data = new HashMap<>();
        data.put("name", "pavan");
        data.put("job", "trainer");

        given()
            .contentType("application/json")
            .body(data)
        .when()
            .post("https://reqres.in/api/users")
        .then()
            .statusCode(201)
            .log().all();
    }

    @Test
    void updateuser() {
        HashMap<String, String> data = new HashMap<>();
        data.put("name", "pavan2");
        data.put("job", "trainer2");

        given()
            .contentType("application/json")
            .body(data)
        .when()
            .put("https://reqres.in/api/users/" + id) // Note the slash before id
        .then()
            .statusCode(200) // PUT usually returns 200 or 204, not 201
            .log().all();
    }
    @Test
    void deleteuser() {
    	given()
    	.when().delete("https://reqres.in/api/users/"+id)
    	.then().statusCode(204).log().all();
    }
    
    
    
    
}
