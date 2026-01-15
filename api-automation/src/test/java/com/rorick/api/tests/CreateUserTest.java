package com.rorick.api.tests;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class CreateUserTest {
	@BeforeSuite
	public void getmethod() {
		System.out.println("Setup");
		
	}
	
	
	@DataProvider(name="validations")
	public Object[][] Validations(){
		
		return new Object[][]{
			{"Step1: call createuser get method"},
			{"Step2: Validate status code "},
			{"Step3: Validate response type is JSON"},
			{"Step4: Top-level status field is success "},
			{"Step5: Message is not empty and contains expected text "}
		};
		
	}
	
	@Test
	public void getUsers() {	
		// Set. baseURI
		RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1";
		
		//Send get request and store the response
		Response response= 
				given().
				when().
				get("/employees");
				
		
		// Print the response
		response.prettyPrint();
		
		// Validate satus code 
		response.then().statusCode(200);
		
		//And response 
		response.then().body("status", org.hamcrest.Matchers.equalTo("success"));
		
	}

}
