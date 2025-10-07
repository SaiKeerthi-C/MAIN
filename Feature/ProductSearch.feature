Feature: Product Search feature
Scenario: Search for a product in the inventory 
Given user opens the browser and lands on the inventory page
When user searches for "backpack"
Then product with name Sauce Labs Backpack should be displayed