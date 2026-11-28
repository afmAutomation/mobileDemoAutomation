Feature: Tests for sauce lab demo app


 @TC01
 Scenario: TC01: Select a product from catalog & navigate to cart page
  Given User launches the App
  When User navigates to Login Page
  And User login with valid credentials
  And User selects "Sauce Labs Backpack (yellow)" product from catalog
  And User navigates to product details page & add the item to cart having
  | quantity  |
  | 1         |
  And User verifies cart page & proceeds to checkout
  And User enters shipping address & proceeds to payment
  And User enters CC payment details
  And User reviews & places the order
  Then User verifies order placed confirmation message