package orangeHRM.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orangeHRM.abstracts.AbstractComponent;

public class OpenTaskPage extends AbstractComponent{
	
	WebDriver driver;
	
	@FindBy(xpath="//div[contains(text(),'Tasks')]")
	private WebElement taskTab;
	
	@FindBy(xpath="//td[contains(text(),'Open Tasks')]")
	private WebElement titleHeader;
	
	@FindBy(xpath="//span[contains(text(),'Create Tasks')]")
	private WebElement createTask;
	
	@FindBy(xpath="//td[@class='pagetitle']")
	private WebElement pageTitle;
	
	@FindBy(xpath="//select[@name='customerId']")
	private WebElement scNewProject;
	
	@FindBy(xpath="//input[@name='customerName']")
	private WebElement enterCustomerName;
	
	@FindBy(xpath="//input[@name='projectName']")
	private WebElement projectName;
	
	@FindBy(xpath="//input[@name='task[0].name']")
	private WebElement taskName;
	
	@FindBy(id="task[0].budgetedTimeStr")
	private WebElement estimation;
	
	@FindBy(id="task[0].deadline")
	private WebElement deadLine;
	
	@FindBy(id="task[0].billingType")
	private WebElement billingType;
	
	@FindBy(id="task[0].markedToBeAddedToUserTasks")
	private WebElement addToTime;
	
	@FindBy(xpath="//input[@value='Create Tasks']")
	private WebElement submitCreateTask;
	
	@FindBy(xpath = "((//a[contains(text(),'Project')])[2]/../../../tr)[last()]/td[2]")
	private WebElement fProjectName;
	
	public OpenTaskPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public String clickOnOpenTask() 
	{
		taskTab.click();
		waitForWebElementToAppear(titleHeader);
		return titleHeader.getText();
	}
	
	public String createTask(String custName,String projName, String tkName, String date2,String dropValue1, String dropValue2) {
		taskTab.click();
		waitForWebElementToAppear(titleHeader);
		createTask.click();
		waitForWebElementToAppear(pageTitle);
		handleListBox(scNewProject, dropValue1);
		enterCustomerName.sendKeys(custName);
		projectName.sendKeys(projName);
		taskName.sendKeys(tkName);
		deadLine.sendKeys(date2);
		handleListBox(billingType, dropValue2);
		submitCreateTask.click();
		submitCreateTask.click();
		waitForWebElementToAppear(fProjectName);
		String finalprojectName=fProjectName.getText();
		return finalprojectName;
	}

}
