Feature: Element section - TextBox page (Input Components) basic actions

  Background:
    Given I am on the LeafGround dashboard

  Scenario: Navigate to Text Box and type into name field
    When I navigate via left menu "Element" -> "Text Box"
    Then I should land on "Text Box" page
    And I type "Rorick" in the name field

  Scenario: Navigate to Text Box and clear a prefilled field
    When I navigate via left menu "Element" -> "Text Box"
    Then I should land on "Text Box" page
    And I clear the typed text field and verify it is empty
