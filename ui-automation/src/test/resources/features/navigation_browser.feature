Feature: Browser section navigation and basic interactions

  Background:
    Given I am on the LeafGround dashboard

  Scenario: Navigate to Alert page and handle a simple alert
    When I navigate via left menu "Browser" -> "Alert"
    Then I should land on "Alert" page
    And I trigger an alert and accept it

  Scenario: Navigate to Frame page and validate frame switch
    When I navigate via left menu "Browser" -> "Frame"
    Then I should land on "Frame" page
    And I switch to a frame and verify an element inside frame is visible

  Scenario: Navigate to Window page and validate new window handling
    When I navigate via left menu "Browser" -> "Window"
    Then I should land on "Window" page
    And I open a new window and switch back to the parent window

  Scenario: Navigate to Drag page and perform drag and drop
    When I navigate via left menu "Browser" -> "Drag"
    Then I should land on "Drag" page
    And I perform a drag and drop action
