package orangeHRM.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangeHRM.abstracts.AbstractComponent;

public class ViewTimeTrackPage extends AbstractComponent{
	
	WebDriver driver;
	
	@FindBy(xpath="(//a[@class='item'])[1]")
	private WebElement viewTimeTrack;
	
	@FindBy(xpath="//td[contains(text(),'View Time-Track')]")
	private WebElement titleHeader;
	
	public ViewTimeTrackPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public String clickOnViewTimeTrack() {
		viewTimeTrack.click();
		waitForWebElementToAppear(titleHeader);
		return titleHeader.getText();
	}
	

}
