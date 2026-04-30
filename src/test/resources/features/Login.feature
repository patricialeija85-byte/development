Feature: Login Functionality for User Authentication
  As a user
  I want to login to the application
  So that I can access my account

  Background:
    Given I am on the login page

  Scenario: Successful login with valid credentials
    When I enter valid credentials
    And I click the login button
    Then I should be redirected to the homepage
    And I should see a welcome message

  Scenario: Failed login with invalid credentials
    When I enter invalid credentials
    And I click the login button
    Then I should see an error message

  Scenario: Login with specific username and password
    When I enter username "john_doe"
    And I enter password "secure_password"
    And I click the login button
    Then I should be redirected to the homepage

  Scenario: Login with empty username
    When I enter password "password123"
    And I click the login button
    Then I should see an error message