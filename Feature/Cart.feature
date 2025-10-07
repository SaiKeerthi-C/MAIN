Feature: Add to cart
Scenario: Verify user should be able to add the product to cart
Given Open the browser of the chrome
When Enter the application url
And Search for “MacBook” in the search box
And Click the search button
And Verify at least one product is displayed
And Add the first product to the cart
Then Verify success message appears
