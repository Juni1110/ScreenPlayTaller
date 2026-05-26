@register
Feature: User registration
  As a new user
  I want to be able to create an account on the platform
  So that I can access all features

  Background:
    Given the user is on the login page

  @smoke
  Scenario: Successful registration of a new account
    When the user registers with name "Auto Tester" and password "Test1234!"
    Then the user should be authenticated

  Scenario: Login with the newly created account
    When the user registers with name "Login Tester" and password "Test1234!"
    And the user logs out
    And the user logs in with the registered account
    Then the user should be authenticated
