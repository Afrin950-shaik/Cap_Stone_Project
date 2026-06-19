Feature: Sign in into the JPetStore account

  Scenario Outline: Login with JPet credentials
    Given User is on Home page
    When User enters username "<username>" and password "<password>"
    And user clicks login button
    Then user login is "<result>"

  Examples:
    | username | password | result |
    | j2ee     | j2ee     | pass   |
    | abcd     | efgh     | fail   |