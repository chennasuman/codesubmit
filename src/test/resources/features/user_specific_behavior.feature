Feature: User Specific Behavior
  As different types of users
  I want to experience the application differently
  So that the system handles various user scenarios appropriately

  Scenario: Problem user with image loading issues
    Given I am on the login page
    When I login with username "problem_user" and password "secret_sauce"
    Then I should be redirected to the products page
    But the product images should not load properly

  Scenario: Performance glitch user with slow loading
    Given I am on the login page
    When I login with username "performance_glitch_user" and password "secret_sauce"
    Then I should be redirected to the products page
    And the page should load within acceptable time limits
    And all functionality should work as expected

  Scenario: Standard user complete shopping flow
    Given I am on the login page
    When I login with username "standard_user" and password "secret_sauce"
    And I add "Sauce Labs Backpack" to the cart
    And I go to the cart page
    And I proceed to checkout
    And I fill in checkout information with "John", "Doe", and "12345"
    And I continue to overview
    And I finish the checkout
    Then I should see the checkout complete page
    And I can return to products page
