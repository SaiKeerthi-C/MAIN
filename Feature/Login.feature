Feature: Login feature
@reg
Scenario: Verify that user is able to login with valid credentials
Given open chrome
When user enters url 
When user enters username 
When user enterd password
And user clicks on login button 
Then user is redirected to homepage

@wip
Scenario: Verify that user is not able to login with invalid credentials
Given open chrome
When user enters url
When user enters username as abcv
When user enters password as eywugusgduhd
And user clicks on login button
Then user is on the same page