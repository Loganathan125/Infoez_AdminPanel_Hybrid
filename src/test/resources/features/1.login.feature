Feature: Infoez Mobile Application login

  @login
  Scenario Outline: verify the login with valid details
    Given the user tap on sign-in button
    When User is on login page
    And User enters the "<username>" of user
    And User enters the "<password>" of password
    When User clicks the sign-in button
    Then User will navigate to the dashboard with "<result>"

    Examples:
      | username         | password    | result |
      # |                  |             | InValid1  |
      # | 1234567899       | 12345       | InValid2  |
      # | admin@infoez.com | Admin       | InValid3  |
      # | admin@infoez.com | ADMIN@123   | InValid4  |
      # | admin@infoez.com | !@$%^&*@!   | InValid5  |
      # | 123456789        | Admin@123   | Invalid6  |
      # | admin@infoez.com | 123456789   | InValid7  |
      # | admininfoez.com  | Admin@123   | InValid8  |
      # |                  | Admin@123   | Invalid9  |
      # | admin@infoez.com |             | Invalid10 |
      | admin@infoez.com | Admin@12345 | valid  |
