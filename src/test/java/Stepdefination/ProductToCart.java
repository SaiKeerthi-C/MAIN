package Stepdefination;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductToCart {
	 WebDriver driver;

	    @Given(" Open the browser of the chrome")
	    public void  Open_the_browser_of_the_chrome() {
	    	
	        
	    }

	    @When("Enter the application url")
	    public void Enter_the_application_url() {
	    	
	       
	    }

	    @Then("Search for “MacBook” in the search box")
	    public void Search_for_MacBook_in_the_search_box() {
	        
	    }

	    @When("Click the search button")
	    public void Click_the_search_button() {
	    	
	    }

	    @And("Verify at least one product is displayed")
	    public void Verify_at_least_one_product_is_displayed() {
	    	
	    }
	    @And("Add the first product to the cart")
	    public void  Add_the_first_product_to_the_cart() {
	    	
	    }
	    @Then("Verify success message appears")
	    public void Verify_success_message_appears() {
	    	
	    }

}
