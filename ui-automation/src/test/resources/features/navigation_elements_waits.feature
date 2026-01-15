Feature: Element section - Waits page practice

  Background:
    Given I am on the LeafGround dashboard

  Scenario: Navigate to Waits and wait for an element to appear
    When I navigate via left menu "Element" -> "Waits"
    Then I should land on "Waits" page
    And I perform an explicit wait until a target element becomes visible
