@api
@employee
Feature: Retrieve employee details
  As a consumer of the Employee API
  I want to retrieve employee information
  So that I can verify employee data is returned correctly

  Background:
    Given the API base URI is "https://dummy.restapiexample.com/api/v1"

  @smoke @get
  Scenario: Retrieve all employee details successfully
    When I send a GET request to "/employees"
    Then the response status code should be 200
    And the response should contain a list of employees
    And each employee should have id, employee_name, employee_salary, employee_age

  @regression @get
  Scenario: Validate employee response structure
    When I send a GET request to "/employees"
    Then the response status code should be 200
    And the response content type should be "application/json"
    And the response body should have field "status" with value "success"