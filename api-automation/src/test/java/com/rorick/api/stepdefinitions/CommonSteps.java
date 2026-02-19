package com.rorick.api.stepdefinitions;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;


public class CommonSteps{
	
	protected Response response;
	
	@Given("the base API URI is {string}")
	public void the_base_api_uri_is(String baseURI) {
		// Write code here that turns the phrase above into concrete actions
		RestAssured.baseURI = baseURI;
	}
	
	@When("I send a GET request to {string}")
	public void i_send_a_get_request_to(String endpoint) {
	    // Write code here that turns the phrase above into concrete actions
		
	    response = given()
	    			.when()
	    			.get(endpoint);
	}
	
	@When("I send a POST request to {string}")
	public void i_send_a_post_request_to(String endpoint) {
	    // Write code here that turns the phrase above into concrete actions
		
	    response = given()
	    			.when()
	    			.post(endpoint);
	}
	
	@Then("the response status code should be {int}")
	public void the_response_status_code_should_be(int expectedStatus) {
		response.then().statusCode(expectedStatus);
	}
	
	@Then("the response content type should be {string}")
	public void the_response_content_type_should_be(String expectedContentType) {

		response.then().contentType(expectedContentType);
	}
	
	@Then("the response body should have field {string} with value {string}")
	public void the_response_body_should_have_field_with_value(String field, String value) {
		response.then().body(field, equalTo(value));
	}
}