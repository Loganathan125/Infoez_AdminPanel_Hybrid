Feature: To verify the create account infoez mobile application

  Scenario Outline: to verify the create customer account
    Given the user click on sign in button
    When the user click on create account button
    And the user click on customer button
    And the user enter name "<name>"
    And the user enter email "<email>"
    And the user Enter password "<password>"
    And the user click on register button
    Then the user should be verify the registerAccount "<expected>"

    Examples:
      | name                | email             | password    | expected |
      |                     | raja@infoez.com   | Test@123    | invalid1 |
      | Raja                |                   | Test@1234   | invalid2 |
      | vhgftrdtesgfgfytfyt | raja@infoez.com   | Test@1234   | invalid3 |
      | Raja                | raja@infoez.com   | test        | invalid4 |
      | !@#$%##@!#@         | raja@infoez.com   | @!@#$#@@!#  | invalid5 |
      | Suresh V            | suresh@infoez.com | suresh@1234 | invalid6 |
      | kiaq                | kiaq@infoez.com   | Kiaq@123    | valid    |

  @create
  Scenario Outline: to verify the create Business Owner Account
    Given the user click on  sign in btn
    When the user click on create account btn
    And the user click on Busines btn
    And the user enter UserName "<username>"
    And the user enter Emailaddress "<emailAddress>"
    And the user Enter PasswordAddress "<passwordAddress>"
    And the user click on register btn
    Then the user should be verify the Business register Account "<expected>"

    Examples:
      | username    | emailAddress      | passwordAddress | expected |
      |             | raja@infoez.com   | Test@123        | invalid1 |
      | Raja        |                   | Test@1234       | invalid2 |
      | Raja        | raja@infoez.com   | test            | invalid4 |
      | !@#$%##@!#@ | raja@infoez.com   | @!@#$#@@!#      | invalid5 |
      | Suresh V    | suresh@infoez.com | suresh@1234     | invalid6 |
# | Vijay               | vijay@infoez.com  | Vijat@123       | valid    |
