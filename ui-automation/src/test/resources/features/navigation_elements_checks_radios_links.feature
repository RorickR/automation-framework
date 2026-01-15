Feature: Element section - CheckBox, Radio, HyperLink basic actions

  Background:
    Given I am on the LeafGround dashboard

  Scenario: Navigate to Check Box and select an option
    When I navigate via left menu "Element" -> "Check Box"
    Then I should land on "Check Box" page
    And I select a checkbox option and verify it is selected

  Scenario: Navigate to Radio Button and choose an option
    When I navigate via left menu "Element" -> "Radio Button"
    Then I should land on "Radio Button" page
    And I select a radio option and verify selection

  Scenario: Navigate to Hyper Link and click a link
    When I navigate via left menu "Element" -> "Hyper Link"
    Then I should land on "Hyper Link" page
    And I click a link and verify navigation happens
