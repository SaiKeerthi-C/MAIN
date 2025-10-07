package Stepdefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FileUploading {
	WebDriver driver;

    @Given("open the chrome browser")
    public void open_the_chrome_browser() {
    	
    	driver=new ChromeDriver();
    }

    @When("enter the url of the code")
    public void enter_the_url_of_the_code() {
       driver.get("https://the-internet.herokuapp.com/upload"); 
    }

    @And("I upload the file \"C:/Users/YourName/Desktop/sample.txt\"")
    public void i_upload_the_file_sample_txt() {
    	 // Locate the file input element and send file path
       driver.findElement(By.id("file-upload"));
    }

    @And("click on the upload button")
    public void click_on_the_upload_button() {
    	 driver.findElement(By.id("file-submit")).click();
        
    }
    @Then("I should see the file name \"sample.txt\" displayed")
    public void i_should_see_the_file_name_sample_txt_displayed() {
    
         driver.quit();
    }
}