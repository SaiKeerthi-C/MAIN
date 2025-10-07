package DataDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DataDriven {

	@Given("user opens the browser")
	public void user_opens_the_browser() {
	   System.out.println("************");
	}

	@When("user enter url")
	public void user_enter_url() {
	   System.out.println(" ############## ");
	}

	@When("user enters username as abcdef")
	public void user_enters_username_as_abcdef() {
		System.out.println("abcdef");
		
	}
	@When("user enters password as wPassword")
	public void user_enters_password_as_wPassword() {
		System.out.println("wPassword");
	}
    @Then("users clicks on login button")
    public void users_clicks_on_login_button() {
    	
    }
}
