Feature: Checkout Process
  As a customer
  I want to complete the checkout process
  So that I can purchase items from the online shop

  Background:
    Given I am logged in as "standard_user"
    And I have added "Sauce Labs Backpack" to the cart

  Scenario: Complete checkout with valid information
    Given I am on the cart page
    When I proceed to checkout
    And I fill in checkout information with "John", "Doe", and "12345"
    And I continue to overview
    And I finish the checkout
    Then I should see the checkout complete page
    And I should see the order confirmation message

  Scenario: Checkout with missing first name
    Given I am on the cart page
    When I proceed to checkout
    And I fill in checkout information with "", "Doe", and "12345"
    And I continue to overview
    Then I should see an error message
    And the error message should contain "First Name is required"

  Scenario: Checkout with missing last name
    Given I am on the cart page
    When I proceed to checkout
    And I fill in checkout information with "John", "", and "12345"
    And I continue to overview
    Then I should see an error message
    And the error message should contain "Last Name is required"

  Scenario: Checkout with missing postal code
    Given I am on the cart page
    When I proceed to checkout
    And I fill in checkout information with "John", "Doe", and ""
    And I continue to overview
    Then I should see an error message
    And the error message should contain "Postal Code is required"

  Scenario: Cancel checkout and return to cart
    Given I am on the cart page
    When I proceed to checkout
    And I cancel the checkout
    Then I should be redirected to the cart page

  Scenario: Verify order summary
    Given I am on the cart page
    When I proceed to checkout
    And I fill in checkout information with "John", "Doe", and "12345"
    And I continue to overview
    Then I should see the checkout overview page
    And I should see the items in my order
    And I should see the total price including tax
