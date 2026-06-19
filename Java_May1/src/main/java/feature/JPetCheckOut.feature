Feature: Checkout

  Scenario: Checkout flow
    Given User is on Home page
    When User enters username "j2ee" and password "j2ee"
    And user clicks login button
    Then user should be logged in
    When user performs checkout process
    Then order should be placed