package orangeHRM.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangeHRM.abstracts.AbstractComponent;

public class LockTimeTrack extends AbstractComponent{
	
	WebDriver driver;
	
	@FindBy(xpath="(//a[@class='item'])[2]")
	private WebElement lockTimeTrack;
	
	@FindBy(xpath="//p[contains(text(),'Lock Time-Track')]")
	private WebElement titleHeader;
	
	public LockTimeTrack(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public String clickOnLockTimeTrack() 
	{
		lockTimeTrack.click();
		waitForWebElementToAppear(titleHeader);
		return titleHeader.getText();
	}

}
