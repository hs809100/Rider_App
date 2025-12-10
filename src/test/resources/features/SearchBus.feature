Feature: Bus Search

  Scenario: Search buses between two cities
    Given the user is on Home screen
    When the user enters origin city "Delhi"
    And the user enters destination city "Mathura"
    And the user selects date "11"
    And the user clicks search bus
