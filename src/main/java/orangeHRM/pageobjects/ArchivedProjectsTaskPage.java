package orangeHRM.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangeHRM.abstracts.AbstractComponent;

public class ArchivedProjectsTaskPage extends AbstractComponent{
	
	WebDriver driver;
	
	@FindBy(xpath="//a[contains(text(),'Archives')]")
	private WebElement archivesLink;
	
	@FindBy(xpath="//td[contains(text(),'Archived Projects & Customers')]")
	private WebElement titleHeader;
	
	public ArchivedProjectsTaskPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public String clickOnArchivesTask() {
		archivesLink.click();
		waitForWebElementToAppear(titleHeader);
		return titleHeader.getText();
	}
	

}

