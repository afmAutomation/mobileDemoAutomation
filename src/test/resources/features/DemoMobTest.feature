Feature: Tests for sauce lab demo app


 @TC01 @TestSuite
 Scenario: TC01: Verify an order is placed successfully for one unit of a product
  Given User launches the App
  When User navigates to Login Page
  And User login with valid credentials
  And User selects "Sauce Labs Backpack (yellow)" product from catalog
  And User navigates to product details page & add the item to cart having
  | quantity  |
  | 1         |
  And User verifies cart page & proceeds to checkout
  And User login with valid credentials
  And User enters shipping address & proceeds to payment
  And User enters CC payment details
  And User reviews & places the order
  Then User verifies order placed confirmation message


 @TC02 @TestSuite
  Scenario: TC02: Verify an order is placed successfully for multiple units of a product
   Given User launches the App
   When User selects "Sauce Labs Backpack (violet)" product from catalog
   And User navigates to product details page & add the item to cart having
   | quantity  |
   | 2         |
   And User verifies cart page & proceeds to checkout
   And User login with valid credentials
   And User enters shipping address & proceeds to payment
   And User enters CC payment details
   And User reviews & places the order
   Then User verifies order placed confirmation message