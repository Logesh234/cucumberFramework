Feature: Search and Place order for a product
@searchproduct
  Scenario Outline: Search Experience of product search in both home and offer page
   Given User is on greecart LandingPage
   When user searched product with shortname <Name> and extracted actual name of product
   Then user searched <Name> with shortname in offers page
   And validate product name in offers page matches with actual name of product
    Examples:
      | Name |
      | Tom  |
      | Beet |