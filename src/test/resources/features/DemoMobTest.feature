Feature: Tests for sauce lab demo app


 @TC01
 Scenario: TC01: Select a product from catalog & navigate to cart page
  Given User launches the App
  When User selects "Sauce Labs Backpack (yellow)" product from catalog
  And User navigates to product details page & add the item to cart
  | quantity  |
  | 1         |