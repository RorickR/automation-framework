Feature: Element section - Button page basic actions

  Background:
    Given I am on the LeafGround dashboard

  Scenario: Navigate to Button page and click a button
    When I navigate via left menu "Element" -> "Button"
    Then I should land on "Button" page
    And I click the "Click" button and verify page reacts

  Scenario: Navigate to Button page and verify disabled button state
    When I navigate via left menu "Element" -> "Button"
    Then I should land on "Button" page
    And I verify the "Disabled" button is not enabled
