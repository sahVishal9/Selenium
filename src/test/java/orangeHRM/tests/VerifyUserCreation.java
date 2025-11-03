package orangeHRM.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import orangeHRM.pageobjects.LoginPage;
import orangeHRM.pageobjects.OpenTaskPage;
import orangeHRM.pageobjects.TimeTrackPage;
import orangeHRM.testComponents.BaseTest;

public class VerifyUserCreation extends BaseTest{
	
//	@Test
//	public void createUserFirstTimeOnly() {
//		
//	}
	
	@Test
	public void createTaskFirstTimeOnly() {
		LoginPage lp=new LoginPage(driver);
		TimeTrackPage ttp=lp.loginApplication2("admin", "manager");
		OpenTaskPage otp=new OpenTaskPage(driver);
		String fProjectName=otp.createTask("Ben2","ERS-Team2", "SDLC-Development2", "Dec 31, 2026","-- new customer --", "Billable");
		String fProjectNameTrim=fProjectName.trim();
		Assert.assertTrue(fProjectNameTrim.equalsIgnoreCase("MYADT"));
	}

}
