Feature: Shopping Cart Functionality
  As a customer
  I want to manage items in my shopping cart
  So that I can control what I purchase

  Background:
    Given I am logged in as "standard_user"
    And I am on the products page

  Scenario: Add single item to cart
    When I add "Sauce Labs Backpack" to the cart
    Then the cart should show 1 item
    And the cart should contain "Sauce Labs Backpack"

  Scenario: Add multiple items to cart
    When I add "Sauce Labs Backpack" to the cart
    And I add "Sauce Labs Bike Light" to the cart
    Then the cart should show 2 items

  Scenario: Remove item from cart
    Given I have added "Sauce Labs Backpack" to the cart
    When I go to the cart page
    And I remove "Sauce Labs Backpack" from the cart
    Then the cart should be empty

  Scenario: View cart contents
    Given I have added "Sauce Labs Backpack" to the cart
    When I go to the cart page
    Then I should see the cart page
    And I should see "Sauce Labs Backpack" in the cart
    And I should see the correct price for the item

  Scenario: Continue shopping from cart
    Given I have added "Sauce Labs Backpack" to the cart
    And I am on the cart page
    When I click continue shopping
    Then I should be redirected to the products page
