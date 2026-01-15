package com.rorick.api.stepdefinitions;

import io.restassured.RestAssured;
import  io.restassured.response.Response;

import  static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class GetUserSteps {

	private Response response;

		@Given("the API base URI is {string}")
		public void the_api_base_uri_is(String string) {
		    // Write code here that turns the phrase above into concrete actions
		    RestAssured.baseURI = string;
			
		}
		@When("I send a GET request to {string}")
		public void i_send_a_get_request_to(String string) {
		    // Write code here that turns the phrase above into concrete actions
			
		    response = given()
		    		.when()
		    		.get(string);
		    
//			int maxRetries=3;
//			int attempt=0;
//			
//			do {
//				attempt++;
//			    response = given()
//			    		.when()
//			    		.get(string);
//			    
//			    if(response.getStatusCode()!=429) {
//			    	break;
//			    	
//			    }
//			    
//			    try {
//					Thread.sleep(2000);
//				} catch (InterruptedException e) {
//					// TODO: handle exception
//					Thread.currentThread().interrupt();
//				
//				}
//				
//			} while (attempt<maxRetries);
//			
//			if(response.getStatusCode()==429) {
//				response.then().log().ifValidationFails();
//				throw new AssertionError("Get request failed with 429 error after" + attempt + "retries");
//	
//			}
//			    
		}
		@Then("the response status code should be {int}")
		public void the_response_status_code_should_be(Integer int1) {
		    // Write code here that turns the phrase above into concrete actions
			response.then().log().ifValidationFails();
			response.then().statusCode(200);
		
		}
		@Then("the response should contain a list of employees")
		public void the_response_should_contain_a_list_of_employees() {
		    // Write code here that turns the phrase above into concrete actions
			response.then().body("data", notNullValue())
					.body("data.size()", greaterThan(0));
		}
		@Then("each employee should have id, employee_name, employee_salary, employee_age")
		public void each_employee_should_have_id_employee_name_employee_salary_employee_age() {
		    // Write code here that turns the phrase above into concrete actions
		  response.then()
		  	.body("data.id", everyItem(notNullValue()))
		  	.body("data.employee_name", everyItem(not(emptyString())))
		  	.body("data.employee_salary", everyItem(notNullValue()))
		  	.body("data.employee_age", everyItem(notNullValue()));
		  
		}
		
		@Then("the response content type should be {string}")
		public void the_response_content_type_should_be(String string) {
		    // Write code here that turns the phrase above into concrete actions
			response.then().contentType(string);
		}

		@Then("the response body should have field {string} with value {string}")
		public void the_response_body_should_have_field_with_value(String string, String string2) {
		    // Write code here that turns the phrase above into concrete actions
			response.then().body(string,equalTo(string2));
		}

	
}
