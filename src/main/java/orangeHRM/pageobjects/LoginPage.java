package orangeHRM.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangeHRM.abstracts.AbstractComponent;

public class LoginPage extends AbstractComponent{

	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
		//initialization
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
		

//====================================
	@FindBy(xpath="//input[@name='username']")
	WebElement username;
	
	@FindBy(xpath="//input[@name='pwd']")
	WebElement password;
	
	@FindBy(id="loginButton")
	WebElement login;
	
	@FindBy(xpath="//span[@class='errormsg']")
	WebElement errorMessage;
	
	
	public TimeTrackPage loginApplication2(String userName,String passwordDet)
	{
		username.sendKeys(userName);
		password.sendKeys(passwordDet);
		login.click();
		TimeTrackPage productCatalogue = new TimeTrackPage(driver);
		return productCatalogue;
		
		
	}
	
	public String getTitleName() {
		String actualTitle=driver.getTitle();
		return actualTitle;
	}
	
//	=======================================
	
//	public ProductCatalogue loginApplication(String email,String password)
//	{
//		userEmail.sendKeys(email);
//		passwordEle.sendKeys(password);
//		submit.click();
//		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
//		return productCatalogue;
//		
//		
//	}
	
	public String getErrorMessage()
	{
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	public void goTo()
	{
		driver.get("http://localhost/login.do");
	}
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
}
