Feature: Place order for a product
@placeorder
  Scenario Outline: Search Experience of product search in both home and offer page
   Given User is on greecart LandingPage
   When user searched product with shortname <Name> and extracted actual name of product
    And  Added "3" items of selected products to cart
   Then user proceeds to checkout and validate the <name> items in checkout page
    And verify user has ability to enter promo code and place the order

    Examples:
      | Name |
      | Tom  |