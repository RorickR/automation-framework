Feature: Table, List, and Misc sections navigation with a small verification

  Background:
    Given I am on the LeafGround dashboard

  # TABLE section
  Scenario: Navigate to Table and verify rows are present
    When I navigate via left menu "Table" -> "Table"
    Then I should land on "Table" page
    And I verify the table has at least 1 row

  Scenario: Navigate to Grid and verify grid is displayed
    When I navigate via left menu "Table" -> "Grid"
    Then I should land on "Grid" page
    And I verify the grid component is visible

  Scenario: Navigate to Calendar and pick a date
    When I navigate via left menu "Table" -> "Calendar"
    Then I should land on "Calendar" page
    And I select a date from the calendar widget

  # LIST section
  Scenario: Navigate to Menu and validate menu items are displayed
    When I navigate via left menu "List" -> "Menu"
    Then I should land on "Menu" page
    And I verify menu items are visible

  Scenario: Navigate to Tree and expand a node
    When I navigate via left menu "List" -> "Tree"
    Then I should land on "Tree" page
    And I expand a tree node and verify children appear

  # MISC section
  Scenario: Navigate to Message and validate a message component
    When I navigate via left menu "Misc" -> "Message"
    Then I should land on "Message" page
    And I trigger a message and verify it is displayed
