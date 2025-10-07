package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//1.WebElements
	//2.Actions/Methods
	//3.Constructors(Initialize the WebElement)
	LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//input[@type='text']")
	WebElement ele;
	public void enterUsername()
	{
		ele.sendKeys("practice"); 
	}
	@FindBy(xpath="//input[@type='password']")
	WebElement pass;
	public void enterPassword()
	{
		pass.sendKeys("SuperSecretPassword!");
	}
	@FindBy(xpath="//button[@type='submit']")
	WebElement loginBtn;
	public void clickOnLoginBtn()
	{
		loginBtn.click();
	}


}