# @profile
Feature: Profile Page Functionality

  Scenario: Admin sees control center on profile and verify the approvals page
    Given the user tap profile button
    When the user should be verify the Admin Profile section
    And the user tap on business moderation menu
    Then the approvals page is displayed

  Scenario: to verify the business moderation menu and claim menu
    Given the user capture the current pending count
    When the user approve the tap pending business
    Then the pending count should decrease by one
    When the admin capture the current pending count
    And the admin reject the first pending business
    Then the pending count should be decrease by one
    And admin tap on claims review
    And the admin approve the claim
    Then the approve claims count should be decrease
    And the admin reject the claim
    Then the reject claims count should be decrease

  Scenario: to verify the user menu
    And the admin tap manage user
    Then the users count,platform members count listed members should match
    And the admin tap suspend button
    And the suspended button should be displayed
    And the admin tap restore button
    Then the suspend button should be displayed

  @admin
  Scenario Outline: to verify the category menu validation
    Given  the admin tap on categories
    When the user verify before category count
    And   tap on new button
    And the admin enter new categories "<New Categories>"
    And the admin tap on add categories
    Then the admin validate the new categories "<result>"
    And the user tap edit option 
    
    Examples:
      | New Categories  | result   |
      | UJHASFHGCDSHFD  | invalid1 |
      | 12345678        | invalid2 |
      | SriBala Clothes | valid    |

  Scenario: verify the claims review menu
    When admin tap claims review
    Then claims review page should be displayed but navigated to approvals page

  Scenario: verify the Manage User Menu
    When admin tap Manage User
    Then User management page shoould be dislayed but navigated to approvals page

  Scenario: verif the Manage Categories
    When admin tap Manager categories
    Then categories Management Page should be displayed but navigated to approvals page

  Scenario: to verify the notification count decreased after opening a notification
    Given the admin tap on notification
    When the user capture the current notification count
    And the user open the first notification
    Then the notification count should decrease by one
