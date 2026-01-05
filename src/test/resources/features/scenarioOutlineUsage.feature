Feature: google and wikipedia home page title and url validation
   As a user
   I want to launch the browser and navigate to google home page and wikipedia home page
   so that I can validate the title and url of both the pages.

  Background: 
    Given user launches the browser

  Scenario Outline: Validate home page title and url
    When user navigates to "<url>"
    Then page title should be "<expectedTitle>"
    And page URL should be "<expectedUrl>"


    Examples: 
      | url                       | expectedTitle | expectedUrl                |
      | https://www.google.com    | Google        | https://www.google.com/    |
      | https://www.wikipedia.org | Wikipedia     | https://www.wikipedia.org/ |
