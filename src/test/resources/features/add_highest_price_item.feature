Feature: Add highest priced item to cart

  Scenario: Login and add highest priced item to the cart
    Given User launches the application "url"
    When User logs in with valid credentials "username" "password"
    Then User identifies and adds the highest priced item to the cart
    And User verifies the highest priced item is added successfully