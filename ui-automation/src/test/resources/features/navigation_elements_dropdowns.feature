Feature: Element section - Dropdown page basic actions

  Background:
    Given I am on the LeafGround dashboard

  Scenario: Navigate to Dropdown and select a tool
    When I navigate via left menu "Element" -> "Dropdown"
    Then I should land on "Dropdown" page
    And I select "Selenium" from the favorite tool dropdown

  Scenario: Navigate to Dropdown and select a country
    When I navigate via left menu "Element" -> "Dropdown"
    Then I should land on "Dropdown" page
    And I select "India" from the country dropdown
