package com.rorick.api.tests;


import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static org.hamcrest.Matchers.*;

import java.util.concurrent.TimeUnit;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class GetUserTest {
		
	Response response;
	
	@BeforeSuite
	public void setBaseURI() {
		
		//RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1/employees";
		RestAssured.baseURI = "https://reqres.in/api/users/2";
		//RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1";
	}
	
	@Test
	public void callGetMethod() {
//		response = 
				given()
				.when()
				.get("/users/2")
				.then()
					.statusCode(200)
					.body("page",equalTo(2))
					.log()
					.all();
					
	}
	

	@DataProvider
	public Object[][] Validations(){
		
		return new Object[][]{
			{"Step1: call createuser get method and print"},
			{"Step2: Validate status code "},
			{"Step3: Validate response type is JSON"},
			{"Step4: Top-level status field is success "},
			{"Step5: Message is not empty and contains expected text "},
			{"Step6: Validate performance: response time under threshold"}
		};
		
	}
	
	@Test(dataProvider="Validations")
	public void createUser(String step) {
		
		//		1. call create user get method
		switch(step) {
		
		case "Step1: call createuser get method and print":
			
			System.out.println("status is" + response.getStatusCode());
			response.then().log().status();
			response.prettyPrint();
			
			break;
			
		case "Step2: Validate status code ":
			
			response.then().statusCode(200);
			break;
			
		case "Step3: Validate response type is JSON":
			
			response.then().contentType("application/json");
			break;
		
		case "Step4: Top-level status field is success ":
			
			response.then().body("status",equalTo("success"));
			break;
			
		case "Step5: Message is not empty and contains expected text ":
			
			response.then().body("message",containsString("Successfully! All records has been fetched."));
			break;
			
		case "Step6: Validate performance: response time under threshold":
			
			response.then().time(lessThan(2l), TimeUnit.SECONDS);
			break;
			
		
		}
	}
	
}
