@api @test
Feature: Retrieve employee details by ID 
As a consumer I want to get the employee details by passing employee ID. 

Background:
Given the base API URI is "https://dummy.restapiexample.com/api/v1"


@smoke
Scenario Outline: Retrieve employee details by passing employee ID 

When I send a g request to "/employee/<employeeId>"
Then the response status code should be 200
And the response body should have field "status" with value "success"
And the response ID should be "<employeeID>"
And the employee name should be "<employeeName>"
And the employee salary should be "<salary>"
And the employee age should be "<age>"

Examples:
      | employeeId | statusCode | employeeName | salary | age |
      | 1          | 200        | Tiger Nixon  | 320800 | 61  |