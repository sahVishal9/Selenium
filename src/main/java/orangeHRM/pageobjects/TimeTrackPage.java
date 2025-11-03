
package orangeHRM.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import orangeHRM.abstracts.AbstractComponent;

public class TimeTrackPage extends AbstractComponent {

	WebDriver driver;
	
	@FindBy(id="logoutLink")
	private WebElement logout;
	
	@FindBy(xpath="//td[contains(text(),'Enter Time-Track')]")
	private WebElement titleHeader;
	
	@FindBy(xpath="(//div[@class='popup_menu_arrow'])[3]")
	private WebElement thirdMenuArrow;
	
	@FindBy(xpath = "//a[contains(text(),'About actiTIME')]")
	private WebElement aboutActiTimeMenu;
	
	@FindBy(xpath="//span[contains(text(),'(build 20792),')]")
	private WebElement buildNo;
	
	@FindBy(xpath = "(//a[@class='gr_nav'])[2]")
	private WebElement headerTime;
	
	By username=By.xpath("//input[@name='username']");
	By userGuide2=By.xpath("//a[contains(text(),'User Guide')]");

	public TimeTrackPage(WebDriver driver) {
		// initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}	
	
	public LoginPage logoutButton() {
	logout.click();
	waitForElementToAppear(username);
	LoginPage lp = new LoginPage(driver);
	return lp;	
	
	}
	
	public String clickOnTimeTrack() {		
		waitForWebElementToAppear(titleHeader);
		return titleHeader.getText();
	}
	
	public String checkBuildNumber() {
		thirdMenuArrow.click();
		waitForWebElementToAppear(aboutActiTimeMenu);
		aboutActiTimeMenu.click();
		waitForWebElementToAppear(buildNo);
		String buildNumb=buildNo.getText();
		return buildNumb;
	}
	public String checkUserGuide() {
		thirdMenuArrow.click();
		waitForWebElementToAppear(aboutActiTimeMenu);
		
		String childTitle=HandleWindows(userGuide2, headerTime);
		return childTitle;

	
	}
}