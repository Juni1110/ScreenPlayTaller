@login
Feature: User authentication
  As a registered user
  I want to be able to log in to the platform
  So that I can access my account features

  Background:
    Given the user is on the login page

  @negative
  Scenario: Failed login with invalid credentials
    When the user logs in with email "noexiste@fake.com" and password "wrongpassword"
    Then the error message "Your email or password is incorrect!" should be displayed

  @negative
  Scenario Outline: Failed login with incorrect data
    When the user logs in with email "<email>" and password "<password>"
    Then the error message "Your email or password is incorrect!" should be displayed
    Examples:
      | email                   | password   |
      | invalido@test.com       | Test1234!  |
      | otro@test.com           | wrongpass  |
