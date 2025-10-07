package Stepdefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class YouTube {
	WebDriver driver;
	@Given("user opens the browser")
	public void user_opens_the_browser() {
		driver = new ChromeDriver();
        driver.manage().window().maximize();
		
	}
	@When ("user navigates to YouTube")
	public void user_navigates_to_YouTube() {
		 driver.get("https://www.youtube.com");
		
	}
	@When("user searches for the Ekadantaya vakratundaya song")
	public void user_searches_for_the_kadantaya_vakratundaya_song() {
		 WebElement search = driver.findElement(By.xpath("//input[@id='search']"));
	        search.sendKeys("Ekadantaya vakratundaya song");
	        search.submit(); 
		
	}
	@When("user clicks the first suggestion")
	public void user_clicks_the_first_suggestion() {
		 driver.findElement(By.xpath("(//ytd-search-suggestion-renderer)[1]")).click();
		
	}
    @Then("user clicks on the first video")
    public void user_clicks_on_first_video() {
    	driver.findElement(By.xpath("(//a[@id='video-title'])[1]")).click();
    }	
    
}
