Feature: Login functionality

  @Smoke
  Scenario: Successful login
    Given user is on the SauceDemo login page
    When user enters username "standard_user" and password "secret_sauce"
    And user clicks the login button
    Then user should see the Products page

  @Regression
  Scenario Outline: Login with different users
    Given user is on the SauceDemo login page
    When user enters username "<username>" and password "<password>"
    And user clicks the login button
    Then login result should be "<expectedResult>"

    Examples:
      | username      | password     | expectedResult |
      | standard_user | secret_sauce | success        |
      | Arshad        | secret_sauce | failure        |
      | Ayub		  | 12344556     | failure      |
