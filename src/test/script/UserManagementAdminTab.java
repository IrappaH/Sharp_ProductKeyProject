package test.script;

import org.openqa.selenium.support.ui.Select;
import org.testng.ITestContext;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.relevantcodes.extentreports.LogStatus;

import cocoro.lib.uiauto.DriverFactory;
import cocoro.lib.uiauto.UIControl;
import pages.HomePage;
import pages.LoginPage;
import pages.UserManagementPage;
import tests.InitialTestSetup;
import util.CSPErrorDetection;

public class UserManagementAdminTab extends InitialTestSetup {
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
	}

	@Test(priority = 1, groups = { "StringVerification", "UI" })
	public void verifyUsermangMenuStringIsDisplayed() throws Exception {
		setTestDesc("Verify that User management menu's is string is displayed");
		softassert = new SoftAssert();
		boolean detectCSPError = CSPErrorDetection.detectCSPError(getDriver());
		if (detectCSPError == true) {
			test.log(LogStatus.FAIL, "The CSP is detected... : " + detectCSPError);
		} else {
			test.log(LogStatus.PASS, "No CSP found....: ");
		}
		String usermngString = homePage.getUsermanagementMenu().getText();
		softassert.assertEquals(usermngString, getLocalizedMessage("UsermangString"));

		if (usermngString.equals(getLocalizedMessage("UsermangString"))) {
			test.log(LogStatus.PASS, "The User management menu's string is match : " + usermngString);
		} else {
			test.log(LogStatus.FAIL, "The User management menu's string is not match : " + usermngString);
		}
		logger.info("The User management menu's string is : " + usermngString);
		softassert.assertAll();
	}

	@Test(priority = 2, groups = { "StringVerification", "UI" })
	public void verifyProductKeyMenuStringIsDisplayed() throws Exception {
		setTestDesc("Verify that product Key manu String is  displayed");
		softassert = new SoftAssert();
		String productKeyString = homePage.getProductKeyMenu().getText();
		softassert.assertEquals(productKeyString, getLocalizedMessage("productKeyString"));
		if (productKeyString.equals(getLocalizedMessage("productKeyString"))) {
			test.log(LogStatus.PASS, "The product Key menu's string is match : " + productKeyString);
		} else {
			test.log(LogStatus.FAIL, "The product Key menu's string is not match : " + productKeyString);
		}
		logger.info("The product Key menu's string is : " + productKeyString);
		softassert.assertAll();
	}

	@Test(priority = 3, groups = { "StringVerification", "UI" })
	public void verifyModelOptionsMenuStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Model and Options menu string is displayed");
		softassert = new SoftAssert();
		UIControl ModelOptionsStringString = homePage.getModelAndOptionMenu();
		softassert.assertEquals(ModelOptionsStringString.getText(), getLocalizedMessage("ModelOptionsString"));
		if (ModelOptionsStringString.getText().equals(getLocalizedMessage("ModelOptionsString"))) {
			test.log(LogStatus.PASS,
					"The Model and Options  menu's string is match : " + ModelOptionsStringString.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The Model and Options  menu's string is not match : " + ModelOptionsStringString.getText());
		}
		logger.info("The Model and Options menu's string is : " + ModelOptionsStringString.getText());
		softassert.assertAll();
	}

	@Test(priority = 4, groups = { "StringVerification", "UI" })
	public void verifysystemMenuStringIsDisplayed() throws Exception {
		setTestDesc("Verify that system menu string is displayed");
		softassert = new SoftAssert();
		UIControl systemStringString = homePage.getSystemMenu();
		softassert.assertEquals(systemStringString.getText(), getLocalizedMessage("systemString"));
		if (systemStringString.getText().equals(getLocalizedMessage("systemString"))) {
			test.log(LogStatus.PASS, "The system menu's string is match : " + systemStringString.getText());
		} else {
			test.log(LogStatus.FAIL, "The system menu's string is not match : " + systemStringString.getText());
		}
		logger.info("The system menu's string is : " + systemStringString.getText());
		softassert.assertAll();
	}

	@Test(priority = 5, groups = { "StringVerification", "UI" })
	public void verifyMyAccountStringIsDisplayed() throws Exception {
		setTestDesc("Verify that My Accountstring is displayed");
		softassert = new SoftAssert();
		UIControl MyAccountString = homePage.getMyAccountBtn();
		softassert.assertEquals(MyAccountString.getText(), getLocalizedMessage("MyAccountString"));
		if (MyAccountString.getText().equals(getLocalizedMessage("MyAccountString"))) {
			test.log(LogStatus.PASS, "The My account menu's string is match : " + MyAccountString.getText());
		} else {
			test.log(LogStatus.FAIL, "The My account menu's string is not match : " + MyAccountString.getText());
		}
		logger.info("The My account string is : " + MyAccountString.getText());
		softassert.assertAll();
	}

	@Test(priority = 6, groups = { "StringVerification", "UI" })
	public void verifyLogoutStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Logout String is displayed");
		softassert = new SoftAssert();
		UIControl LogoutString = homePage.getLogoutBtn();
		softassert.assertEquals(LogoutString.getText(), getLocalizedMessage("LogoutString"));
		if (LogoutString.getText().equals(getLocalizedMessage("LogoutString"))) {
			test.log(LogStatus.PASS, "The Logout menu's string is match : " + LogoutString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Logout menu's string is not match : " + LogoutString.getText());
		}
		logger.info("The Logout String  is : " + LogoutString.getText());
		softassert.assertAll();
	}

	@Test(priority = 7, groups = { "StringVerification", "UI" })
	public void verifyadministratorTabStringIsDisplayed() throws Exception {
		setTestDesc("Verify that administrator tab String is displayed");
		softassert = new SoftAssert();
		String administratorString = homePage.getAdminTabFrmUsermanagement().getText();
		softassert.assertEquals(administratorString, getLocalizedMessage("administratorTabString"));
		if (administratorString.equals(getLocalizedMessage("administratorTabString"))) {
			test.log(LogStatus.PASS, "The administrator tab string is match : " + administratorString);
		} else {
			test.log(LogStatus.FAIL, "The administrator tab string is not match : " + administratorString);
		}
		logger.info("The administrator tab  String  is : " + administratorString);
		softassert.assertAll();
	}

	@Test(priority = 8, groups = { "StringVerification", "UI" })
	public void verifyuserTabStringIsDisplayed() throws Exception {
		setTestDesc("Verify that user tab String is displayed");
		softassert = new SoftAssert();
		String usertabString = homePage.getUserTabFrmUsermanagement().getText();
		softassert.assertEquals(usertabString, getLocalizedMessage("userTabString"));
		if (usertabString.equals(getLocalizedMessage("userTabString"))) {
			test.log(LogStatus.PASS, "The user tab string is match : " + usertabString);
		} else {
			test.log(LogStatus.FAIL, "The user tab string is not match : " + usertabString);
		}
		logger.info("The user tab  String  is : " + usertabString);
		softassert.assertAll();
	}

	// table header AdministratorID
	@Test(priority = 9, groups = { "StringVerification", "UI" })
	public void verifyAdministratorIDIsDisplayed() throws Exception {
		setTestDesc("Verify that table header Administrator ID's String is displayed");
		softassert = new SoftAssert();
		userManageAdminTab = new UserManagementPage(getDriver());
		String AdministratorIDString = userManageAdminTab.getAdministratorID().getText();
		softassert.assertEquals(AdministratorIDString, getLocalizedMessage("AdministratorID"));
		if (AdministratorIDString.equals(getLocalizedMessage("AdministratorID"))) {
			test.log(LogStatus.PASS, "The table header Administrator ID's string is match : " + AdministratorIDString);
		} else {
			test.log(LogStatus.FAIL,
					"The table header Administrator ID's string is not match : " + AdministratorIDString);
		}
		logger.info("The table header Administrator ID's string  is : " + AdministratorIDString);
		softassert.assertAll();
	}

	@Test(priority = 10, groups = { "StringVerification", "UI" })
	public void verifyNameIsDisplayed() throws Exception {
		setTestDesc("Verify that table header name's string is displayed");
		softassert = new SoftAssert();
		UIControl NameString = userManageAdminTab.getName();
		softassert.assertEquals(NameString.getText(), getLocalizedMessage("name"));
		if (NameString.getText().equals(getLocalizedMessage("name"))) {
			test.log(LogStatus.PASS, "The table header name's string is match : " + NameString.getText());
		} else {
			test.log(LogStatus.FAIL, "The table header name's string is not match : " + NameString.getText());
		}
		logger.info("The table header name's string is : " + NameString.getText());
		softassert.assertAll();
	}

	@Test(priority = 11, groups = { "StringVerification", "UI" })
	public void verifyemailAddressIsDisplayed() throws Exception {
		setTestDesc("Verify that table header emailaddress's string is displayed");
		softassert = new SoftAssert();
		UIControl emailAddressString = userManageAdminTab.getemailAddress();
		softassert.assertEquals(emailAddressString.getText(), getLocalizedMessage("emailaddress"));
		if (emailAddressString.getText().equals(getLocalizedMessage("emailaddress"))) {
			test.log(LogStatus.PASS,
					"The table header email address's string is match : " + emailAddressString.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The table header email address's string is not match : " + emailAddressString.getText());
		}
		logger.info("The table header email address's string is : " + emailAddressString.getText());
		softassert.assertAll();
	}

	@Test(priority = 12, groups = { "StringVerification", "UI" })
	public void verifyRegionIsDisplayed() throws Exception {
		setTestDesc("Verify that table header region's string is displayed");
		softassert = new SoftAssert();
		UIControl RegionString = userManageAdminTab.getRegion();
		softassert.assertEquals(RegionString.getText(), getLocalizedMessage("region"));
		if (RegionString.getText().equals(getLocalizedMessage("region"))) {
			test.log(LogStatus.PASS, "The table header region's string is match : " + RegionString.getText());
		} else {
			test.log(LogStatus.FAIL, "The table header region's string is not match : " + RegionString.getText());
		}
		logger.info("The table header region's string is : " + RegionString.getText());
		softassert.assertAll();
	}

	@Test(priority = 13, groups = { "StringVerification", "UI" })
	public void verifyActionIsDisplayed() throws Exception {
		setTestDesc("Verify that table header action's string is displayed");
		softassert = new SoftAssert();
		UIControl ActionString = userManageAdminTab.getAction();
		softassert.assertEquals(ActionString.getText(), getLocalizedMessage("action"));
		if (ActionString.getText().equals(getLocalizedMessage("action"))) {
			test.log(LogStatus.PASS, "The table header action's string is match : " + ActionString.getText());
		} else {
			test.log(LogStatus.FAIL, "The table header action's string is not match : " + ActionString.getText());
		}
		logger.info("The table header action's string is : " + ActionString.getText());
		softassert.assertAll();
	}

	// Create button
	@Test(priority = 14, groups = { "StringVerification", "UI" })
	public void verifyCreatebtnIsDisplayed() throws Exception {
		setTestDesc("Verify that create button's string is displayed");
		softassert = new SoftAssert();
		UIControl CreatebuttonString = userManageAdminTab.getCreatebutton();
		softassert.assertEquals(CreatebuttonString.getText(), getLocalizedMessage("CreateNew"));
		if (CreatebuttonString.getText().equals(getLocalizedMessage("CreateNew"))) {
			test.log(LogStatus.PASS, "The create button's string is match : " + CreatebuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The create button's string is not match : " + CreatebuttonString.getText());
		}
		logger.info("The create button's string is : " + CreatebuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 15, groups = { "StringVerification", "UI" })
	public void verifyNewadministratorregistrationstring() throws Exception {
		setTestDesc("Verify that Newadministratorregistrationstring page is displayed");
		softassert = new SoftAssert();
		userManageAdminTab.getCreatebutton().click();
		logger.info("Clicked on Newadministratorregistrationstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.Newadministratorregistrationstring();
		softassert.assertEquals(CreateNewbuttonString.getText(),
				getLocalizedMessage("Newadministratorregistrationstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("Newadministratorregistrationstring"))) {
			test.log(LogStatus.PASS,
					"The Newadministratorregistrationstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The Newadministratorregistrationstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Newadministratorregistrationstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 16, groups = { "StringVerification", "UI" })
	public void verifynewadministratorstring() throws Exception {
		setTestDesc("Verify that new administrator string page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on newadministratorstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.newadministratorstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("newadministratorstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("newadministratorstring"))) {
			test.log(LogStatus.PASS, "The newadministratorstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The newadministratorstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The newadministratorstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 17, groups = { "StringVerification", "UI" })
	public void verifyAdministratorIDstring() throws Exception {
		setTestDesc("Verify that AdministratorID string page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on AdministratorIDstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.AdministratorIDStringFrmCreateNew();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("AdministratorIDstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("AdministratorIDstring"))) {
			test.log(LogStatus.PASS, "The AdministratorIDstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The AdministratorIDstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The AdministratorIDstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 18, groups = { "StringVerification", "UI" })
	public void verifyAdministratornamestring1() throws Exception {
		setTestDesc("Verify that Administratornamestring1 page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Administratornamestring1 button....");
		UIControl CreateNewbuttonString = userManageAdminTab.Administratornamestring1();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("Administratornamestring1"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("Administratornamestring1"))) {
			test.log(LogStatus.PASS, "The Administratornamestring1 is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Administratornamestring1 is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Administratornamestring1 is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 19, groups = { "StringVerification", "UI" })
	public void verifyemailaddressstring1() throws Exception {
		setTestDesc("Verify that emailaddressstring1 page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on emailaddressstring1 button....");
		UIControl CreateNewbuttonString = userManageAdminTab.emailaddressstring1();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("emailaddressstring1"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("emailaddressstring1"))) {
			test.log(LogStatus.PASS, "The emailaddressstring1 is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The emailaddressstring1 is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The emailaddressstring1 is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 20, groups = { "StringVerification", "UI" })
	public void verifyRetypestring() throws Exception {
		setTestDesc("Verify that Retypestring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Retypestring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.Retypestring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("Retypestring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("Retypestring"))) {
			test.log(LogStatus.PASS, "The Retypestring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Retypestring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Retypestring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 21, groups = { "StringVerification", "UI" })
	public void verifyregionstring1() throws Exception {
		setTestDesc("Verify that regionstring1 page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on regionstring1 button....");
		UIControl CreateNewbuttonString = userManageAdminTab.regionstring1();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("regionstring1"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("regionstring1"))) {
			test.log(LogStatus.PASS, "The regionstring1 is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The regionstring1 is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The regionstring1 is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 22, groups = { "StringVerification", "UI" })
	public void verifyLockcontrolstring() throws Exception {
		setTestDesc("Verify that Lockcontrolstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Lockcontrolstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.Lockcontrolstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("Lockcontrolstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("Lockcontrolstring"))) {
			test.log(LogStatus.PASS, "The Lockcontrolstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Lockcontrolstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Lockcontrolstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 23, groups = { "StringVerification", "UI" })
	public void verifyadministrationpermissionsstring() throws Exception {
		setTestDesc("Verify that administrationpermissionsstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on administrationpermissionsstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.administrationpermissionsstring();
		softassert.assertEquals(CreateNewbuttonString.getText(),
				getLocalizedMessage("administrationpermissionsstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("administrationpermissionsstring"))) {
			test.log(LogStatus.PASS,
					"The administrationpermissionsstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The administrationpermissionsstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The administrationpermissionsstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 24, groups = { "StringVerification", "UI" })
	public void verifyprivilegedadministrationstring() throws Exception {
		setTestDesc("Verify that privilegedadministrationstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on privilegedadministrationstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.privilegedadministrationstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("privilegedadministrationstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("privilegedadministrationstring"))) {
			test.log(LogStatus.PASS,
					"The privilegedadministrationstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The privilegedadministrationstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The privilegedadministrationstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 25, groups = { "StringVerification", "UI" })
	public void verifysetadministratorprivilegesstring() throws Exception {
		setTestDesc("Verify that setadministratorprivilegesstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on setadministratorprivilegesstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.setadministratorprivilegesstring();
		softassert.assertEquals(CreateNewbuttonString.getText(),
				getLocalizedMessage("setadministratorprivilegesstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("setadministratorprivilegesstring"))) {
			test.log(LogStatus.PASS,
					"The setadministratorprivilegesstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The setadministratorprivilegesstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The setadministratorprivilegesstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 26, groups = { "StringVerification", "UI" })
	public void verifydeletingproductkeystring() throws Exception {
		setTestDesc("Verify that deletingproductkeystring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on deletingproductkeystring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.deletingproductkeystring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("deletingproductkeystring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("deletingproductkeystring"))) {
			test.log(LogStatus.PASS, "The deletingproductkeystring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The deletingproductkeystring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The deletingproductkeystring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 27, groups = { "StringVerification", "UI" })
	public void verifyDealeraccountstring() throws Exception {
		setTestDesc("Verify that Dealeraccountstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Dealeraccountstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.Dealeraccountstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("Dealeraccountstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("Dealeraccountstring"))) {
			test.log(LogStatus.PASS, "The Dealeraccountstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Dealeraccountstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Dealeraccountstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 28, groups = { "StringVerification", "UI" })
	public void verifyspecialusersstring() throws Exception {
		setTestDesc("Verify that specialusersstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on specialusersstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.specialusersstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("specialusersstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("specialusersstring"))) {
			test.log(LogStatus.PASS, "The specialusersstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The specialusersstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The specialusersstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 29, groups = { "StringVerification", "UI" })
	public void verifySystemDataUserstring() throws Exception {
		setTestDesc("Verify that SystemDataUserstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on SystemDataUserstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.SystemDataUserstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("SystemDataUserstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("SystemDataUserstring"))) {
			test.log(LogStatus.PASS, "The SystemDataUserstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The SystemDataUserstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The SystemDataUserstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 30, groups = { "StringVerification", "UI" })
	public void verifyUnlockUserstring() throws Exception {
		setTestDesc("Verify that UnlockUserstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on UnlockUserstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.UnlockUserstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("UnlockUserstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("UnlockUserstring"))) {
			test.log(LogStatus.PASS, "The UnlockUserstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The UnlockUserstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The UnlockUserstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 31, groups = { "StringVerification", "UI" })
	public void verifySpeedCTOUserstring() throws Exception {
		setTestDesc("Verify that SpeedCTOUserstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on SpeedCTOUserstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.SpeedCTOUserstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("SpeedCTOUserstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("SpeedCTOUserstring"))) {
			test.log(LogStatus.PASS, "The SpeedCTOUserstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The SpeedCTOUserstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The SpeedCTOUserstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 32, groups = { "StringVerification", "UI" })
	public void verifyPasswordResetUserstring() throws Exception {
		setTestDesc("Verify that PasswordResetUserstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on PasswordResetUserstring button....");
		UIControl CreateNewbuttonString = userManageAdminTab.PasswordResetUserstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("PasswordResetUserstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("PasswordResetUserstring"))) {
			test.log(LogStatus.PASS, "The PasswordResetUserstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The PasswordResetUserstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The PasswordResetUserstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
		userManageAdminTab.getCancelButton().click();
		softassert.assertAll();
	}

	@Test(priority = 33, groups = { "StringVerification", "UI" })
	public void verifyAttributeDisplayFrmActiondropdownIsDisplayed() throws Exception {
		setTestDesc("Verify Attribute Display From the Action dropd-own Is Displayed");
		softassert = new SoftAssert();
		Select select = new Select(userManageAdminTab.getDropDown().getRawWebElement());
		select.selectByVisibleText("属性表示");
		logger.info("The attribute displayed page is opened");
		UIControl adminPrivillageString = userManageAdminTab.AdminPrivillageClosseString();
		softassert.assertEquals(adminPrivillageString.getAttribute("value"), getLocalizedMessage("close"));
		if (adminPrivillageString.getAttribute("value").equals(getLocalizedMessage("close"))) {
			test.log(LogStatus.PASS,
					"The close button string is match : " + adminPrivillageString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL,
					"The close button string is not match : " + adminPrivillageString.getAttribute("value"));
		}
		logger.info("The close button string is : " + adminPrivillageString.getAttribute("value"));

		userManageAdminTab.AdminPrivillageClosseString().click();
		softassert.assertAll();
	}

	@Test(priority = 34, groups = { "StringVerification", "UI" })
	public void verifyChangesFrmActiondropdownIsDisplayed() throws Exception {
		setTestDesc("Verify Changes From the Action dropd-own Is Displayed");
		softassert = new SoftAssert();
		Select select = new Select(userManageAdminTab.getDropDown().getRawWebElement());
		select.selectByVisibleText("変更");
		logger.info("The change page is opened");

		UIControl updateString = userManageAdminTab.updatebtnString();
		softassert.assertEquals(updateString.getAttribute("value"), getLocalizedMessage("updatebtnString"));
		if (updateString.getAttribute("value").equals(getLocalizedMessage("updatebtnString"))) {
			test.log(LogStatus.PASS, "The update button string is match : " + updateString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The update button string is not match : " + updateString.getAttribute("value"));
		}
		userManageAdminTab.updatebtnString().click();
		softassert.assertAll();
	}

	@Test(priority = 35, groups = { "StringVerification", "UI" })
	public void verifyCreateNewPage() throws Exception {
		setTestDesc("Verify that create new page is displayed");
		softassert = new SoftAssert();
		userManageAdminTab.getCreatebutton().click();
		logger.info("Clicked on create new button....");
		UIControl CreateNewbuttonString = userManageAdminTab.getCreateNewbutton();
		softassert.assertEquals(CreateNewbuttonString.getAttribute("value"), getLocalizedMessage("CreateNew"));
		if (CreateNewbuttonString.getAttribute("value").equals(getLocalizedMessage("CreateNew"))) {
			test.log(LogStatus.PASS,
					"The create new button's string is match : " + CreateNewbuttonString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL,
					"The create new button's string is not match : " + CreateNewbuttonString.getAttribute("value"));
		}
		logger.info("The create new button's string is : " + CreateNewbuttonString.getAttribute("value"));
		userManageAdminTab.getCancelButton().click();
		softassert.assertAll();
	}

	@Test(priority = 36, groups = { "StringVerification", "UI" })
	public void verifyCancelbuttone() throws Exception {
		setTestDesc("Verify that cancel button is displayed from create new page ");
		softassert = new SoftAssert();
		userManageAdminTab.getCreatebutton().click();
		logger.info("Clicked on create new button....");
		UIControl CancelButtonString = userManageAdminTab.getCancelButton();
		softassert.assertEquals(CancelButtonString.getText(), getLocalizedMessage("Cancelbutton"));
		if (CancelButtonString.getText().equals(getLocalizedMessage("Cancelbutton"))) {
			test.log(LogStatus.PASS, "The Cancel button's string is match : " + CancelButtonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Cancel button's string is not match : " + CancelButtonString.getText());
		}
		logger.info("The create new button's string is : " + CancelButtonString.getText());
		userManageAdminTab.getCancelButton().click();
		softassert.assertAll();
	}

}
