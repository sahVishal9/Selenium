package orangeHRM.abstracts;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import orangeHRM.pageobjects.OrderPage;

public class AbstractComponent {
	
	WebDriver driver;
	WebDriverWait wait;

	public AbstractComponent(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css = "[routerlink*='cart']")
	WebElement cartHeader;
	
	@FindBy(css = "[routerlink*='myorders']")
	WebElement orderHeader;


	public void waitForElementToAppear(By findBy) {

		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));

	}
	
	public void waitForWebElementToAppear(WebElement findBy) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}
	

	public void waitForElementToDisappear(WebElement ele) throws InterruptedException
	{
		Thread.sleep(1000);

	}
	
	public void handledMouseOver(WebElement wb) {
		Actions actions=new Actions(driver);
		actions.moveToElement(wb).build().perform();
	}
	public String HandleWindows(By ele2, WebElement ele3) {
		String parentWindow = driver.getWindowHandle();
        System.out.println("Parent Window ID: " + parentWindow);
        driver.findElement(ele2).click();
        Set<String> allWindows = driver.getWindowHandles();
        String titleChild="";
        for (String handle : allWindows) {
            if (!handle.equals(parentWindow)) {
                driver.switchTo().window(handle);
                waitForWebElementToAppear(ele3); 
                titleChild=driver.getTitle();
                driver.close();
            }
        }        
        driver.switchTo().window(parentWindow);
        return titleChild;
	}
	
	public void handleListBox(WebElement ele1,String ele2) {
		Select sc=new Select(ele1);
		sc.selectByVisibleText(ele2);
	}
	

}
