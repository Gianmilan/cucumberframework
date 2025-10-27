Feature: E-commerce Login Feature (Basic)
  As a registered user
  I want to login to the e-commerce site
  So that I can access my account

  Background:
    Given I am on the login page

  Scenario: Successful login with valid credentials
    When I enter username "standard_user"
    And I enter password "secret_sauce"
    And I click the login button
    Then I should be redirected to the dashboard
    And I should see a welcome message "Welcome back, Test User"

  Scenario: Failed login with invalid credentials
    When I enter username "standard_user"
    And I enter password "secret_sau"
    And I click the login button
    Then I should see an error message "Invalid username or password"
    And I should remain on the login page

  Scenario Outline: Login with multiple invalid credentials
    When I enter username "<username>"
    And I enter password "<password>"
    And I click the login button
    Then I should see an error message "<error_message>"

    Examples:
      | username         | password     | error_message                 |
      |                  | secret_sauce | Username is required          |
      | test@example.com |              | Password is required          |
      | standard_use     | secret_sauce | Please enter a valid username |
      | test@example.com | 123          | Wrong password                |