@products
Feature: Product search
  As a platform user
  I want to be able to search products by name
  So that I can quickly find what I need

  Background:
    Given the user is on the products page

  @smoke
  Scenario: Search for an existing product
    When the user searches for the product "Blue Top"
    Then at least 1 product should be found

  @smoke
  Scenario: Search for another existing product
    When the user searches for the product "Men Tshirt"
    Then at least 1 product should be found

  Scenario Outline: Search by product name
    When the user searches for the product "<product>"
    Then at least 1 product should be found
    Examples:
      | product          |
      | Stylish Dress    |
      | Sleeveless Dress |
      | Summer White Top |
