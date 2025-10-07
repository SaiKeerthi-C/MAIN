package Stepdefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Instalogin {
	WebDriver driver;
	@Given ("open browser")
	public void open_the_browser()
	{
		driver=new ChromeDriver();
	}
	@When("user enters the url in the browser")
	public void user_enters_the_url_in_the_browser() {
	  driver.get("https://www.instagram.com/accounts/login/?next=https%3A%2F%2Fwww.instagram.com%2Freels%2FDJJzCrdPlB1%2F%3Fhl%3Den%26__coig_login%3D1#");
	}

	@When("user enters the username")
	public void user_enters_the_username() {
	    driver.findElement(By.xpath("(//input[@class='_aa4b _add6 _ac4d _ap35'])[1]")).sendKeys("dads_girl_114");
	}

	@When("user enters the password")
	public void user_enters_the_password() {
	   driver.findElement(By.xpath("(//input[@class='_aa4b _add6 _ac4d _ap35'])[2]")).sendKeys("Saikeerthi");
	}

	@When("user clicks on the login button")
	public void user_clicks_on_the_login_button() {
		driver.findElement(By.xpath("(//div[@class='x9f619 xjbqb8w x78zum5 x15mokao x1ga7v0g x16uus16 xbiv7yw x1xmf6yo x1e56ztr x11hdunq x11gldyt x1n2onr6 x1plvlek xryxfnj x1c4vz4f x2lah0s xdt5ytf xqjyukv x1qjc9v5 x1oa3qoh x1nhvcw1'])[1]")).click();
	}

	@Then("user navigate to the next page")
	public void user_navigate_to_the_next_page() {
	    System.out.println("user navigates to the homepage");
	}

}
