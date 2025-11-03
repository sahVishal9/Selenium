package orangeHRM.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangeHRM.abstracts.AbstractComponent;

public class CorporateSchedulePage extends AbstractComponent{
	
	WebDriver driver;
	
	@FindBy(xpath="//div[contains(text(),'Work Schedule')]")
	private WebElement workSchLink;
	
	@FindBy(xpath="//td[contains(text(),'Corporate Schedule')]")
	private WebElement titleCorp;
	
	public CorporateSchedulePage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public String clickOnCorparateSch() {
		workSchLink.click();
		waitForWebElementToAppear(titleCorp);
		return titleCorp.getText();
	}
	

}

