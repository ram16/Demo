Feature: Verify login functionality on Saucedemo

  Scenario: Verify Saucedemo login page
    Given User launches the application "url"
    When User logs in with valid credentials "username" "password"
    Then User should see the Products page
    And A screenshot is captured as "login_success"
