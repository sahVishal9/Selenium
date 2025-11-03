package orangeHRM.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangeHRM.abstracts.AbstractComponent;

public class UserListPage extends AbstractComponent{
	
	WebDriver driver;
	
	@FindBy(xpath="//div[contains(text(),'Users')]")
	private WebElement userLink;
	
	@FindBy(xpath="//div[contains(text(),'User List')]")
	private WebElement titleHeader;
	
	@FindBy(xpath="(//span[contains(text(),'User')])[1]")
	private WebElement userButton;
	
	@FindBy(id = "")
	private WebElement fname;
	
	@FindBy(id = "")
	private WebElement lname;
	
	@FindBy(id = "")
	private WebElement emailAddress;
	
	@FindBy(id = "")
	private WebElement userName;
	
	@FindBy(id = "")
	private WebElement pass;
	
	@FindBy(id = "")
	private WebElement confirmPass;
	
	
	
	
	
	
	
	public UserListPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public String clickOnUserTab() {
		userLink.click();
		waitForWebElementToAppear(titleHeader);
		return titleHeader.getText();
	}
	public 

}

