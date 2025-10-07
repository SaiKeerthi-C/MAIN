Feature: File uploading
Scenario: Verify that user is able to upload the file
Given open the chrome browser
When enter the url of the code
And I upload the file "C:/Users/YourName/Desktop/sample.txt"
And click on the upload button
Then I should see the file name "sample.txt" displayed 

