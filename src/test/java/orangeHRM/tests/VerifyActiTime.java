package orangeHRM.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import orangeHRM.pageobjects.LoginPage;
import orangeHRM.pageobjects.TimeTrackPage;
import orangeHRM.testComponents.BaseTest;

public class VerifyActiTime extends BaseTest {
	
@Test
public void verifyBuildNumber() 
	{
	  String expectedTitle="actiTIME - Login";
	  LoginPage lp=new LoginPage(driver);
	  TimeTrackPage ttp=lp.loginApplication2("admin", "manager");
	  String buildNumb=ttp.checkBuildNumber();
	  Assert.assertTrue(buildNumb.equalsIgnoreCase("(build 20792),"));
	
	}

@Test
public void verifyUserGuide() {
	  LoginPage lp=new LoginPage(driver);
	  TimeTrackPage ttp=lp.loginApplication2("admin", "manager");
	  String childTitle=ttp.checkUserGuide();
	  String fTitle=childTitle.trim();
	  Assert.assertTrue(fTitle.equalsIgnoreCase("actiTIME - User Guide"));
}


}
