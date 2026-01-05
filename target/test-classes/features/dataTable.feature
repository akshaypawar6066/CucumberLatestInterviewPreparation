Feature: Bank Account Opening feature

  Scenario: Open Bank account with nominee details
    Given User should be at account page
    When User enters account holder and nominee details
     |FirstName|LastName |Age|
     |Akshay  |Pawar    |28  |
     |Sachin  |Pawar    |34  |
    And Click on Create Account Button
    Then Account with Nominee should get created
