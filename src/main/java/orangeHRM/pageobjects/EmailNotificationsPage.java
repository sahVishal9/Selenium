package orangeHRM.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangeHRM.abstracts.AbstractComponent;

public class EmailNotificationsPage extends AbstractComponent{
	
	WebDriver driver;
	
	@FindBy(xpath="//div[contains(text(),'Notifications')]")
	private WebElement notificationLink;
	
	@FindBy(xpath="//span[contains(text(),'Email Notifications')]")
	private WebElement titleNotification;
	
	public EmailNotificationsPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public String clickOnNotification() {
		notificationLink.click();
		waitForWebElementToAppear(titleNotification);
		return titleNotification.getText();
	}

}
