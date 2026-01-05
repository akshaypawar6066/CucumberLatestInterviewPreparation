Feature: verify login functionality of the applicaton

  Background: 
    Given user is on login page

  @Smoke @Sanity
  Scenario: Verify login functionality with Valid credentials
    When user enters valid username and password
    And user clicks on login button
    Then user should be logged in successfully

  Scenario: Verify login functionality with InValid credentials
    When user enters invalid username and password
    And user clicks on login button
    Then error message should be displayed

  @wip
  Scenario: Verify login functionality with Empty credentials
    When user clicks on login button
    Then validation message should be shown
