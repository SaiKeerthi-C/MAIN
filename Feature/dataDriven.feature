Feature: dataDriven feature
Scenario: verify that user is not able to login with invalid credentials
Given user opens the browser
When user enter url
And user enters username as abcdef
And user enters password as wPassword
Then users clicks on login button  

