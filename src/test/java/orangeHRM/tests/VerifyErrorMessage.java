package orangeHRM.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import orangeHRM.pageobjects.LoginPage;
import orangeHRM.pageobjects.TimeTrackPage;
import orangeHRM.testComponents.BaseTest;

public class VerifyErrorMessage extends BaseTest{
  @Test
  public void invalidLogin() {
	    LoginPage lp=new LoginPage(driver);
		TimeTrackPage ttp=lp.loginApplication2("admin1", "manager");
		String error=lp.getErrorMessage();
		Assert.assertEquals(error, "Username or Password is invalid. Please try again.");
		
  }
}
