package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest {
	//1.Test---> @Test
	@Test
	public void verifyLoginFunctionality()
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://practice.expandtesting.com/login");
		LoginPage lp=new LoginPage(driver);
		lp.enterUsername();
		lp.enterPassword();
		lp.clickOnLoginBtn();
		
		
		
	}
	
	
}

