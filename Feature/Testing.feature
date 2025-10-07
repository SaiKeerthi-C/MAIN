Feature: Testing
Scenario: Verify user is able to login the instagarm
Given open the browser
When user enters the url in the browser
When user enters the username
And user enters the password
And user clicks on the login button
Then user navigate to the next page