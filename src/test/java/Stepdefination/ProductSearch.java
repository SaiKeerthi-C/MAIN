package Stepdefination;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductSearch {
	WebDriver driver;
	@Given("user opens the browser and lands on the inventory page")
	public void user_opens_the_browser_and_lands_on_the_inventory_page(){
		    driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.saucedemo.com/");
	        driver.findElement(By.id("user-name")).sendKeys("standard_user");
	        driver.findElement(By.id("password")).sendKeys("secret_sauce");
	        driver.findElement(By.id("login-button")).click();
	}
	@When("user searches for \"backpack\"")
	public void user_searches_for(String searchTerm) {
	    System.out.println("User wants to search for: " + searchTerm);
    	
    }
	@Then("product with name {string} should be displayed")
	public void product_should_be_displayed(String expectedProduct) {
	    WebElement productTitle = driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']"));
	    String actualProduct = productTitle.getText();
	    Assert.assertEquals("Product name mismatch!", expectedProduct, actualProduct);
	    System.out.println("Product found: " + actualProduct);
    } 
}
