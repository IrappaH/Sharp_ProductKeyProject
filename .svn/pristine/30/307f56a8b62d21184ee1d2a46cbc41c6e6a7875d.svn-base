package test.script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.ITestContext;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.relevantcodes.extentreports.LogStatus;

import cocoro.lib.uiauto.DriverFactory;
import cocoro.lib.uiauto.UIControl;
import junit.framework.Assert;
import pages.HomePage;
import pages.LoginPage;
import pages.UserManagementPage;
import tests.InitialTestSetup;
import util.CSPErrorDetection;

public class UserManagementUserTab extends InitialTestSetup {
	private HomePage homePage = null;
	private UserManagementPage userManageAdminTab = null;
	private SoftAssert softassert = null;
	private CSPErrorDetection cspError = null;

	@BeforeClass(alwaysRun = true)
	public void login(ITestContext context) throws Exception {
		setupClassCommonSteps(context);
		this.config.ReadConfig(context);
		setDriver(new DriverFactory().createDriver(this.config).getDriver());
		LoginPage loginPage = goToLoginPage();
		loginPage.userNameTxtbox().sendKeys(getConfiguredUser());
		loginPage.passwordTxtbox().sendKeys(getConfiguredPassword());
		homePage = loginPage.homePage();
		homePage.getUserTabFrmUsermanagement().click();		
	}

	@Test(priority = 1, groups = { "StringVerification", "UI" })
	public void verifyUserIDIsDisplayed() throws Exception {
		setTestDesc("Verify that table header User ID's String is displayed");
		softassert = new SoftAssert();
		userManageAdminTab = new UserManagementPage(getDriver());
		boolean detectCSPError = CSPErrorDetection.detectCSPError(getDriver());
		if (detectCSPError == true) {
			test.log(LogStatus.FAIL, "The CSP is detected... : " + detectCSPError);
		} else {
			test.log(LogStatus.PASS, "No CSP found....: ");
		}
		String usermngString = homePage.getUsermanagementMenu().getText();
		softassert.assertEquals(usermngString, getLocalizedMessage("UsermangString"));

		
		UIControl UserIDString = userManageAdminTab.getUserID();
		softassert.assertEquals(UserIDString.getText(), getLocalizedMessage("UserID"));
		if (UserIDString.getText().equals(getLocalizedMessage("UserID"))) {
			test.log(LogStatus.PASS, "The table header User ID's string is match : " + UserIDString.getText());
		} else {
			test.log(LogStatus.FAIL, "The table header User ID's string is not match : " + UserIDString.getText());
		}
		logger.info("The table header User ID's string  is : " + UserIDString.getText());
		softassert.assertAll();
	}

	@Test(priority = 2, groups = { "StringVerification", "UI" })
	public void verifyName1IsDisplayed() throws Exception {
		setTestDesc("Verify that table header name1's string is displayed");
		softassert = new SoftAssert();
		UIControl Name1String = userManageAdminTab.getNameFromUsertabHeader();
		softassert.assertEquals(Name1String.getText(), getLocalizedMessage("name1"));
		if (Name1String.getText().equals(getLocalizedMessage("name1"))) {
			test.log(LogStatus.PASS, "The table header name1's string is match : " + Name1String.getText());
		} else {
			test.log(LogStatus.FAIL, "The table header name1's string is not match : " + Name1String.getText());
		}
		logger.info("The table header name1's string is : " + Name1String.getText());
		softassert.assertAll();
	}

	@Test(priority = 3, groups = { "StringVerification", "UI" })
	public void verifyemailAddress1IsDisplayed() throws Exception {
		setTestDesc("Verify that table header emailaddress1's string is displayed");
		softassert = new SoftAssert();
		UIControl emailAddress1String = userManageAdminTab.getEmailAddressFrmUserTab();
		softassert.assertEquals(emailAddress1String.getText(), getLocalizedMessage("emailaddress1"));
		if (emailAddress1String.getText().equals(getLocalizedMessage("emailaddress1"))) {
			test.log(LogStatus.PASS,
					"The table header email address1's string is match : " + emailAddress1String.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The table header email address1's string is not match : " + emailAddress1String.getText());
		}
		logger.info("The table header email address1's string is : " + emailAddress1String.getText());
		softassert.assertAll();
	}

	@Test(priority = 4, groups = { "StringVerification", "UI" })
	public void verifyUserTypeIsDisplayed() throws Exception {
		setTestDesc("Verify that table header UserType string is displayed");
		softassert = new SoftAssert();
		
		UIControl UserTypeString = userManageAdminTab.getUserTypeFrmUserTab();
		softassert.assertEquals(UserTypeString.getText(), getLocalizedMessage("UsertypString"));
		if (UserTypeString.getText().equals(getLocalizedMessage("UsertypString"))) {
			test.log(LogStatus.PASS, "The table header UserType string is match : " + UserTypeString.getText());
		} else {
			test.log(LogStatus.FAIL, "The table header UserType string is not match : " + UserTypeString.getText());
		}
		logger.info("The table header UserType string is : " + UserTypeString.getText());
		softassert.assertAll();
	}

	@Test(priority = 5, groups = { "StringVerification", "UI" })
	public void verifyAction1IsDisplayed() throws Exception {
		setTestDesc("Verify that table header action1's string is displayed");
		softassert = new SoftAssert();
		UIControl Action1String = userManageAdminTab.getActionFrmUserTab();
		softassert.assertEquals(Action1String.getText(), getLocalizedMessage("action1"));
		if (Action1String.getText().equals(getLocalizedMessage("action1"))) {
			test.log(LogStatus.PASS, "The table header action1's string is match : " + Action1String.getText());
		} else {
			test.log(LogStatus.FAIL, "The table header action1's string is not match : " + Action1String.getText());
		}
		logger.info("The table header action1's string is : " + Action1String.getText());
		softassert.assertAll();
	}

	@Test(priority = 6, groups = { "StringVerification", "UI" })
	public void verifyCreatebtn1IsDisplayed() throws Exception {
		setTestDesc("Verify that create button's string is displayed");
		softassert = new SoftAssert();
		UIControl Createbutton1String = userManageAdminTab.createButtonFrmUserTab();
		softassert.assertEquals(Createbutton1String.getText(), getLocalizedMessage("CreateNew1"));
		if (Createbutton1String.getText().equals(getLocalizedMessage("CreateNew1"))) {
			test.log(LogStatus.PASS, "The create1 button's string is match : " + Createbutton1String.getText());
		} else {
			test.log(LogStatus.FAIL, "The create1 button's string is not match : " + Createbutton1String.getText());
		}
		logger.info("The create1 button's string is : " + Createbutton1String.getText());
		softassert.assertAll();
	}

	@Test(priority = 7, groups = { "StringVerification", "UI" })
	public void verifyCreateNewPage1() throws Exception {
		setTestDesc("Verify that create new page is displayed");
		softassert = new SoftAssert();
		userManageAdminTab.createButtonFrmUserTab().click();
		logger.info("Clicked on create new button....");
		UIControl CreateNewbutton1String = userManageAdminTab.getCreateNewbuttonFrmUserTab();
		softassert.assertEquals(CreateNewbutton1String.getAttribute("value"), getLocalizedMessage("CreateNew1"));
		if (CreateNewbutton1String.getAttribute("value").equals(getLocalizedMessage("CreateNew1"))) {
			test.log(LogStatus.PASS,
					"The create new button's string is match : " + CreateNewbutton1String.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL,
					"The create new button's string is not match : " + CreateNewbutton1String.getAttribute("value"));
		}
		logger.info("The create new button's string is : " + CreateNewbutton1String.getAttribute("value"));
		softassert.assertAll();
	}

	@Test(priority = 8, groups = { "StringVerification", "UI" })
	public void verifyCancelbutton1() throws Exception {
		setTestDesc("Verify that cancel button is displayed from create new page ");
		softassert = new SoftAssert();
		logger.info("Clicked on create new button....");
		UIControl CancelButton1String = userManageAdminTab.getCancelButtonFrmUserTab();
		softassert.assertEquals(CancelButton1String.getText(), getLocalizedMessage("Cancelbutton1"));
		if (CancelButton1String.getText().equals(getLocalizedMessage("Cancelbutton1"))) {
			test.log(LogStatus.PASS, "The Cancel button1's string is match : " + CancelButton1String.getText());
		} else {
			test.log(LogStatus.FAIL, "The Cancel button1's string is not match : " + CancelButton1String.getText());
		}
		logger.info("The create new button's string is : " + CancelButton1String.getText());
		userManageAdminTab.getCancelButtonFrmUserTab().click();
		softassert.assertAll();
	}

	@Test(priority = 9, groups = { "StringVerification", "UI" })
	public void verifyNewuserregistrationstring() throws Exception {
		setTestDesc("Verify that Newuserregistrationstring page is displayed");
		softassert = new SoftAssert();
		userManageAdminTab.createButtonFrmUserTab().click();
		softassert = new SoftAssert();
		logger.info("Clicked on Newuserregistrationstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.Newuserregistrationstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("Newuserregistrationstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("Newuserregistrationstring"))) {
			test.log(LogStatus.PASS, "The Newuserregistrationstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Newuserregistrationstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Newuserregistrationstring is : " + CreateNewbuttonString.getText());
		userManageAdminTab.getCancelButtonFrmUserTab().click();
		softassert.assertAll();
	}

	@Test(priority = 10, groups = { "StringVerification", "UI" })
	public void verifynewuseryouwanttocreatestring() throws Exception {
		setTestDesc("Verify that newuseryouwanttocreatestring page is displayed");
		softassert = new SoftAssert();
		userManageAdminTab.createButtonFrmUserTab().click();
		logger.info("Clicked on newuseryouwanttocreatestring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.newuseryouwanttocreatestring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("newuseryouwanttocreatestring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("newuseryouwanttocreatestring"))) {
			test.log(LogStatus.PASS, "The newuseryouwanttocreatestring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The newuseryouwanttocreatestring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The newuseryouwanttocreatestring is : " + CreateNewbuttonString.getText());
		userManageAdminTab.getCancelButtonFrmUserTab().click();
		softassert.assertAll();
	}

	@Test(priority = 11, groups = { "StringVerification", "UI" })
	public void verifyUsertypestring() throws Exception {
		setTestDesc("Verify that Usertypestring page is displayed");
		softassert = new SoftAssert();
		// landinguserManageAdminTab.getUserTabFrmUsermanagement().click();
		logger.info("Clicked on Usertype string button....");
		userManageAdminTab.createButtonFrmUserTab().click();
		UIControl CreateNewbuttonString = userManageAdminTab.Usertypestring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("starUsertype"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("starUsertype"))) {
			test.log(LogStatus.PASS, "The Usertypestring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Usertypestring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Usertypestring is : " + CreateNewbuttonString.getText());
		userManageAdminTab.getCancelButtonFrmUserTab().click();
		softassert.assertAll();
	}

	// wrong method
	@Test(priority = 12, groups = { "StringVerification", "UI" })
	public void verifyregisterandfillstring() throws Exception {
		setTestDesc("Verify that registerandfillstring page is displayed");
		softassert = new SoftAssert();
		userManageAdminTab.createButtonFrmUserTab().click();
		logger.info("Clicked on registerandfillstring button....");
		String getNewRegUsr = userManageAdminTab.getStringRegNewUser().getText();
		softassert.assertEquals(getNewRegUsr, getLocalizedMessage("ERgetNewRegUsr"));
		if (getNewRegUsr.equals(getLocalizedMessage("ERgetNewRegUsr"))) {
			test.log(LogStatus.PASS, "The Usertypestring is match : " + getNewRegUsr);
		} else {
			test.log(LogStatus.FAIL, "The Usertypestring is not match : " + getNewRegUsr);
		}
		logger.info("The Usertype string is : " + getNewRegUsr);
		userManageAdminTab.getCancelButtonFrmUserTab().click();
		softassert.assertAll();

	}
	// verifying create new page UI
	@Test(priority = 13, groups = { "StringVerification", "UI" })
	public void verifyUseIDstring() throws Exception {
		setTestDesc("verify that UseIDstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on UseIDstring button....");
		userManageAdminTab.createButtonFrmUserTab().click();
		UIControl CreateNewbuttonString = userManageAdminTab.UseIDstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("UseIDstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("UseIDstring"))) {
			test.log(LogStatus.PASS, "The UseIDstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The UseIDstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The UseIDstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 14, groups = { "StringVerification", "UI" })
	public void verifyUsernamestring() throws Exception {
		setTestDesc("Verify that Usernamestring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Usernamestring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.getUserNameString();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("Usernamestring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("Usernamestring"))) {
			test.log(LogStatus.PASS, "The Usernamestring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Usernamestring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Usernamestring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 15, groups = { "StringVerification", "UI" })
	public void verifypasswordstring() throws Exception {
		setTestDesc("Verify that passwordstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on passwordstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.getPasswordString();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("passwordstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("passwordstring"))) {
			test.log(LogStatus.PASS, "The passwordstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The passwordstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The passwordstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 16, groups = { "StringVerification", "UI" })
	public void verifyReenterpasswordstring() throws Exception {
		setTestDesc("Verify that Reenterpasswordstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Reenterpasswordstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.getReEnterPasswordString();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("Reenterpasswordstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("Reenterpasswordstring"))) {
			test.log(LogStatus.PASS, "The Reenterpasswordstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Reenterpasswordstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Reenterpasswordstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 17, groups = { "StringVerification", "UI" })
	public void verifyLockcontrol1string() throws Exception {
		setTestDesc("Verify that Lockcontrol1string page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Lockcontrol string button....");
		UIControl CreateNewbuttonString = userManageAdminTab.getLockControlStringFrmUsertab();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("Lockcontrol1string"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("Lockcontrol1string"))) {
			test.log(LogStatus.PASS, "The Lockcontrol1string is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Lockcontrol1string is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Lockcontrol1string is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

}
