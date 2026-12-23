Feature: Purchase Product Store

  As a customer
  I want to browse the product catalog
  So that I can find products I want to purchase

  Background:
    Given the customer is on the product store page

  @E2E_TestCase
  Scenario Outline: Successfully purchase a product from each category
    When the user chooses the category "<Category>"
    And selects the product "<Product>"
    Then the selected product is displayed along with its description
    When the user adds the product to the cart
    Then the system confirms that the product has been successfully added
    When the user accesses the cart
    Then the previously added product is displayed
    When the user completes the purchase process
    Then the system displays the thanks message for your purchase

     #Category: {Phones, Laptops, Monitors}
    Examples:
      | Category | Product          |
      | Phones   | Nokia lumia 1520 |
      | Laptops  | Dell i7 8gb      |
      | Monitors | ASUS Full HD     |

