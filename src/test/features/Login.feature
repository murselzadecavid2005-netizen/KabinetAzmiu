@Login
Feature: Login function
  Scenario Outline: Successful login with valid credentials
    Given The user navigates to the homepage
    And The user enters email "<email>"
    When The user enters password "<password>"
    Then Clicks on the Daxil ol button and proceeds to the homepage

    Examples:
      | email            | password |
      | murselzade_cavid | 5Ty7Jk   |