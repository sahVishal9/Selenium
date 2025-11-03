package orangeHRM.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import orangeHRM.pageobjects.ArchivedProjectsTaskPage;
import orangeHRM.pageobjects.CompletedTasksPage;
import orangeHRM.pageobjects.CorporateSchedulePage;

import orangeHRM.pageobjects.EmailNotificationsPage;
import orangeHRM.pageobjects.LockTimeTrack;
import orangeHRM.pageobjects.LoginPage;
import orangeHRM.pageobjects.OpenTaskPage;
import orangeHRM.pageobjects.ProjectCustomerTaskPage;
import orangeHRM.pageobjects.SavedReportPage;
import orangeHRM.pageobjects.TimeTrackPage;
import orangeHRM.pageobjects.UserListPage;
import orangeHRM.pageobjects.ViewTimeTrackPage;
import orangeHRM.testComponents.BaseTest;

public class ValidationLinksData extends BaseTest{

	
	
	@Test

  public void verifyLoginLogout() {
	  String expectedTitle="actiTIME - Login";
	  LoginPage lp=new LoginPage(driver);
	  TimeTrackPage ttp=lp.loginApplication2("admin", "manager");
	  LoginPage lp2=ttp.logoutButton();
	  String actualTitleString=lp2.getTitleName();
	  Assert.assertTrue(actualTitleString.equalsIgnoreCase(expectedTitle));
	  
  }
  
  @Test
  public void verifyAllLinks() {
	  LoginPage lp=new LoginPage(driver);
	  TimeTrackPage ttp=lp.loginApplication2("admin", "manager");
	  String actualtitle=ttp.clickOnTimeTrack();
	  Assert.assertTrue(actualtitle.equalsIgnoreCase("Enter Time-Track"));
	  ViewTimeTrackPage vttp=new ViewTimeTrackPage(driver);
	  String titleView=vttp.clickOnViewTimeTrack();
	  String titleViewTrack=titleView.trim();
	  Assert.assertTrue(titleViewTrack.equalsIgnoreCase("View Time-Track"));
	  LockTimeTrack ltt=new LockTimeTrack(driver);
	  String titleLock=ltt.clickOnLockTimeTrack();
	  String titleLockTimeTrack=titleLock.trim();
	  Assert.assertTrue(titleLockTimeTrack.equalsIgnoreCase("Lock Time-Track"));
	  OpenTaskPage otp=new OpenTaskPage(driver);
	  String titleTask=otp.clickOnOpenTask();
	  String titleOpenTask=titleTask.trim();
	  Assert.assertTrue(titleOpenTask.equalsIgnoreCase("Open Tasks"));
	  CompletedTasksPage ctp=new CompletedTasksPage(driver);
	  String titleCompleted=ctp.clickOnCompletedTask();
	  String titleCompletedTask=titleCompleted.trim();
	  Assert.assertTrue(titleCompletedTask.equalsIgnoreCase("Completed Tasks"));
	  ProjectCustomerTaskPage pctp=new ProjectCustomerTaskPage(driver);
	  String titleProjCust=pctp.clickOnProjectCustomerTask();
	  String ProjCustTask=titleProjCust.trim();
	  Assert.assertTrue(ProjCustTask.equalsIgnoreCase("Active Customers and Projects"));
	  ArchivedProjectsTaskPage aptp=new ArchivedProjectsTaskPage(driver);
	  String titleArchTask=aptp.clickOnArchivesTask();
	  String archTask=titleArchTask.trim();
	  Assert.assertTrue(archTask.equalsIgnoreCase("Archived Projects & Customers"));
	  SavedReportPage srp=new SavedReportPage(driver);
	  String titleSaveReport=srp.clickOnSavedReport();
	  String title=titleSaveReport.trim();
	  Assert.assertTrue(title.equalsIgnoreCase("Saved Reports")); 
	  UserListPage ulp=new UserListPage(driver);
	  String titleUserTab=ulp.clickOnUserTab();
	  String titleUserList=titleUserTab.trim();
	  Assert.assertTrue(titleUserList.equalsIgnoreCase("User List"));
	  CorporateSchedulePage csp=new CorporateSchedulePage(driver);	  
	  String titleCorprateSch=csp.clickOnCorparateSch();
	  String titleCorpSch=titleCorprateSch.trim();
	  Assert.assertTrue(titleCorpSch.equalsIgnoreCase("Corporate Schedule"));
	  EmailNotificationsPage enp=new EmailNotificationsPage(driver);
	  String titleEmailNoti=enp.clickOnNotification();
	  String titleNotification=titleEmailNoti.trim();
	  Assert.assertTrue(titleNotification.equalsIgnoreCase("Email Notifications"));
	  
  }
}
