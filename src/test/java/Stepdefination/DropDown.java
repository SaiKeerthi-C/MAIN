package Stepdefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DropDown {

	    WebDriver driver;
		@Given("open the browser")
	    public void open_the_browser() {
	       driver=new ChromeDriver();
	    }

	    @When("enter the url")
	    public void enter_the_url() {
	      driver.get("https://the-internet.herokuapp.com/checkboxes"); 
	      driver.manage().window().maximize();
	    }

	    @And("select the checkboxes")
	    public void select_the_checkboxes() throws InterruptedException {
	      driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")); 
	      Thread.sleep(3000);
	    }

	    @Then("both checkboxes should be selected")
	    public void both_checkboxes_should_be_selected() {
	       driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")); 
	    }

	

}
