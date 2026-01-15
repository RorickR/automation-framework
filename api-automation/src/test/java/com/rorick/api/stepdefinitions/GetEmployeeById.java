package com.rorick.api.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


public class GetEmployeeById {
	
	private Response response;
	
	@Given("the base API URI is {string}")
	public void the_base_api_uri_is(String string) {
	    // Write code here that turns the phrase above into concrete actions
		RestAssured.baseURI = string;
	}

	@When("I send a GET request to {string}")
	public void i_send_a_get_request_to(String string) {
		response = given()
				.log().all()
				.when()
				.get(string);
	}
	
	@Then("the response ID should be {string}")
	public void the_response_id_should_be(String string) {
	    // Write code here that turns the phrase above into concrete actions
		response.then().body("id",equalTo(string));

	}

	@Then("the employee name should be {string}")
	public void the_employee_name_should_be(String string) {
	    // Write code here that turns the phrase above into concrete actions
		response.then().body("employee_name", equalTo(string));
	}

	@Then("the employee salary should be {string}")
	public void the_employee_salary_should_be(String string) {
	    // Write code here that turns the phrase above into concrete actions
		response.then().body("employee_salary", equalTo(string));
	}

	@Then("the employee age should be {string}")
	public void the_employee_age_should_be(String string) {
	    // Write code here that turns the phrase above into concrete actions
		response.then().body("employee_age", notNullValue());
	}

}
