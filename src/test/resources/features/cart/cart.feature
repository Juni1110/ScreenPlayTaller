@cart
Feature: Shopping cart
  As a platform user
  I want to be able to add products to the cart
  So that I can manage my purchases

  Background:
    Given the user is on the products page

  @smoke
  Scenario: Add the first product to the cart
    When the user views the details of product number 1
    And the user adds the product to the cart
    And the user navigates to the cart
    Then the cart should contain 1 product

  Scenario: Add multiple products to the cart
    When the user views the details of product number 1
    And the user adds the product to the cart
    And the user goes back to the products page
    When the user views the details of product number 2
    And the user adds the product to the cart
    And the user navigates to the cart
    Then the cart should contain 2 products
