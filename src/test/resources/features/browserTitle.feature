Feature: google home page validations
   As a user
   I want to launch the browser and navigate to google home page
   so that I can validate the title and URL of the home page.

  Background: 
    Given user launches the browser
    When user navigates to "https://www.google.com"

  Scenario: Validate Google homepage title
    Then page title should be "Google"

  Scenario: Validate Google homepage URL
    Then page URL should be "https://www.google.com/"
