package orangeHRM.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangeHRM.abstracts.AbstractComponent;

public class ProjectCustomerTaskPage extends AbstractComponent{
	
	WebDriver driver;
	
	@FindBy(xpath="//a[contains(text(),'Projects & Customers')]")
	private WebElement projectCustomerTask;
	
	@FindBy(xpath="//td[contains(text(),'Active Customers and Projects')]")
	private WebElement titleHeader;
	
	public ProjectCustomerTaskPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public String clickOnProjectCustomerTask() {
		projectCustomerTask.click();
		waitForWebElementToAppear(titleHeader);
		return titleHeader.getText();
	}
	

}
