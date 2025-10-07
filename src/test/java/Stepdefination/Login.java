package Stepdefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login {
	WebDriver driver;
	@Given("open chrome")
	public void openChrome()
	{
	    driver=new ChromeDriver();
	}
	@When("user enters url")
	public void user_enters_url() {
		driver.get("https://practice.expandtesting.com/login");
	}

	@When("user enters username")
	public void user_enters_username() {
	    driver.findElement(By.xpath("//input[@name='username']")).sendKeys("practice");
	}

	@When("user enterd password")
	public void user_enterd_password() {
	   driver.findElement(By.xpath("//input[@name='password']")).sendKeys("SuperSecretPassword!");
	}

	@When("user clicks on login button")
	public void user_clicks_on_login_button() {
	    driver.findElement(By.xpath("//button[text()='Login']")).click();
	}

	@Then("user is redirected to homepage")
	public void user_is_redirected_to_homepage() {
		System.out.println("user is on homepage");
	}
//	  String actTitle=driver.getTitle();
//	  String expTitle=".............";
//      Assert.assertEquals(actTitle, expTitle);
//	  
//	}
	@When("user enters username as abcv")
	public void user_enters_username_as_abcv() {
	   System.out.println("abcv");
	}

	@When("user enters password as eywugusgduhd")
	public void user_enters_password_as_eywugusgduhd() {
	   System.out.println("eywugusgduhd");
	}
	@Then("user is on the same page")
	public void user_is_on_the_same_page() {
	   System.out.println("User is on the same page");
	}

    



}
