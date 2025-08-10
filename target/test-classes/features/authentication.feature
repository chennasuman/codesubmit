Feature: User Authentication
  As a user of the online shop
  I want to be able to log in with different user accounts
  So that I can access the shop based on my user type

  Background:
    Given I am on the login page

  Scenario: Successful login with standard user
    When I login with username "standard_user" and password "secret_sauce"
    Then I should be redirected to the products page
    And I should see the products page title "Products"

  Scenario: Login failure with locked out user
    When I login with username "locked_out_user" and password "secret_sauce"
    Then I should see an error message
    And I should remain on the login page
    And the error message should contain "Sorry, this user has been locked out"

  Scenario: Login with invalid credentials
    When I login with username "invalid_user" and password "wrong_password"
    Then I should see an error message
    And I should remain on the login page

  Scenario: Login with empty credentials
    When I click the login button without entering credentials
    Then I should see an error message
    And the error message should contain "Username is required"

  Scenario: Successful logout
    Given I am logged in as "standard_user"
    When I logout from the application
    Then I should be redirected to the login page
