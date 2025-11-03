package orangeHRM.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangeHRM.abstracts.AbstractComponent;

public class CompletedTasksPage extends AbstractComponent{
	
	WebDriver driver;
	
	@FindBy(xpath="//a[contains(text(),'Completed Tasks')]")
	private WebElement completedTaskLink;
	
	@FindBy(xpath="//td[contains(text(),'Completed Tasks')]")
	private WebElement titleHeader;
	
	public CompletedTasksPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public String clickOnCompletedTask() {
		completedTaskLink.click();
		waitForWebElementToAppear(titleHeader);
		return titleHeader.getText();
	}
	

}
