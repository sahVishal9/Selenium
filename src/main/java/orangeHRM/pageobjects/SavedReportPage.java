package orangeHRM.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangeHRM.abstracts.AbstractComponent;

public class SavedReportPage extends AbstractComponent{
	
	WebDriver driver;
	
	@FindBy(xpath="//div[contains(text(),'Reports')]")
	private WebElement reportTab;
	
	@FindBy(xpath="//td[contains(text(),'Saved Reports')]")
	private WebElement titleReport;
	
	public SavedReportPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public String clickOnSavedReport() 
	{
		reportTab.click();
		waitForWebElementToAppear(titleReport);
		return titleReport.getText();
		}
	

}

