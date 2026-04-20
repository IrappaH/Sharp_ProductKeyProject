package test.script;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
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

public class UserManagementTest extends InitialTestSetup {
	HomePage landingHomePage = null;
	UserManagementPage homePage = null;
	String projectPath = System.getProperty("user.dir");

	private SoftAssert softassert = null;

	@BeforeClass(alwaysRun = true)
	public void login(ITestContext context) throws Exception {
		setupClassCommonSteps(context);
		this.config.ReadConfig(context);
		setDriver(new DriverFactory().createDriver(this.config).getDriver());
		LoginPage loginPage = goToLoginPage();
		loginPage.userNameTxtbox().sendKeys(getConfiguredUser());
		loginPage.passwordTxtbox().sendKeys(getConfiguredPassword());
		landingHomePage = loginPage.homePage();

	}

	@Test(priority = 1, groups = { "StringVerification", "UI" })
	public void VerifyUsermangMenuStringIsDisplayed() throws Exception {
		setTestDesc("Verify that User management menu's is string is displayed");
		softassert = new SoftAssert();
		landingHomePage.getUsermanagementTab().click();
		homePage = new UserManagementPage(getDriver());
		// home.getDefaultUsermangString();
		String usermngString = homePage.getUsermangString().getText();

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
	public void VerifyProductKeyMenuStringIsDisplayed() throws Exception {
		setTestDesc("Verify that product Key manu String is  displayed");
		softassert = new SoftAssert();
		UIControl productKeyString = homePage.getProductkeyMenu();

		softassert.assertEquals(productKeyString.getText(), getLocalizedMessage("productKeyString"));
		if (productKeyString.getText().equals(getLocalizedMessage("productKeyString"))) {
			test.log(LogStatus.PASS, "The product Key menu's string is match : " + productKeyString.getText());
		} else {
			test.log(LogStatus.FAIL, "The product Key menu's string is not match : " + productKeyString.getText());
		}
		logger.info("The product Key menu's string is : " + productKeyString.getText());
		softassert.assertAll();
	}

	@Test(priority = 3, groups = { "StringVerification", "UI" })
	public void VerifyModelOptionsMenuStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Model and Options menu string is displayed");
		softassert = new SoftAssert();
		UIControl ModelOptionsStringString = homePage.getProductModelAndOptionMenu();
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
	public void VerifysystemMenuStringIsDisplayed() throws Exception {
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
	public void VerifyMyAccountStringIsDisplayed() throws Exception {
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
	public void VerifyLogoutStringIsDisplayed() throws Exception {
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
	public void VerifyadministratorTabStringIsDisplayed() throws Exception {
		setTestDesc("Verify that administrator tab String is displayed");
		softassert = new SoftAssert();
		UIControl administratorString = homePage.getadministratorTab();
		softassert.assertEquals(administratorString.getText(), getLocalizedMessage("administratorTabString"));
		if (administratorString.getText().equals(getLocalizedMessage("administratorTabString"))) {
			test.log(LogStatus.PASS, "The administrator tab string is match : " + administratorString.getText());
		} else {
			test.log(LogStatus.FAIL, "The administrator tab string is not match : " + administratorString.getText());
		}
		logger.info("The administrator tab  String  is : " + administratorString.getText());
		softassert.assertAll();
	}

	@Test(priority = 8, groups = { "StringVerification", "UI" })
	public void VerifyuserTabStringIsDisplayed() throws Exception {
		setTestDesc("Verify that user tab String is displayed");
		softassert = new SoftAssert();
		UIControl usertabString = homePage.getuserTab();
		softassert.assertEquals(usertabString.getText(), getLocalizedMessage("userTabString"));
		if (usertabString.getText().equals(getLocalizedMessage("userTabString"))) {
			test.log(LogStatus.PASS, "The user tab string is match : " + usertabString.getText());
		} else {
			test.log(LogStatus.FAIL, "The user tab string is not match : " + usertabString.getText());
		}
		logger.info("The user tab  String  is : " + usertabString.getText());
		softassert.assertAll();
	}

	// table header
	@Test(priority = 9, groups = { "StringVerification", "UI" })
	public void VerifyAdministratorIDIsDisplayed() throws Exception {
		setTestDesc("Verify that table header Administrator ID's String is displayed");
		softassert = new SoftAssert();
		UIControl AdministratorIDString = homePage.getAdministratorID();
		softassert.assertEquals(AdministratorIDString.getText(), getLocalizedMessage("AdministratorID"));
		if (AdministratorIDString.getText().equals(getLocalizedMessage("AdministratorID"))) {
			test.log(LogStatus.PASS,
					"The table header Administrator ID's string is match : " + AdministratorIDString.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The table header Administrator ID's string is not match : " + AdministratorIDString.getText());
		}
		logger.info("The table header Administrator ID's string  is : " + AdministratorIDString.getText());
		softassert.assertAll();
	}

	@Test(priority = 10, groups = { "StringVerification", "UI" })
	public void VerifyNameIsDisplayed() throws Exception {
		setTestDesc("Verify that table header name's string is displayed");
		softassert = new SoftAssert();
		UIControl NameString = homePage.getName();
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
	public void VerifyemailAddressIsDisplayed() throws Exception {
		setTestDesc("Verify that table header emailaddress's string is displayed");
		softassert = new SoftAssert();
		UIControl emailAddressString = homePage.getemailAddress();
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
	public void VerifyRegionIsDisplayed() throws Exception {
		setTestDesc("Verify that table header region's string is displayed");
		softassert = new SoftAssert();
		UIControl RegionString = homePage.getRegion();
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
	public void VerifyActionIsDisplayed() throws Exception {
		setTestDesc("Verify that table header action's string is displayed");
		softassert = new SoftAssert();
		UIControl ActionString = homePage.getAction();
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
	public void VerifyCreatebtnIsDisplayed() throws Exception {
		setTestDesc("Verify that create button's string is displayed");
		softassert = new SoftAssert();
		UIControl CreatebuttonString = homePage.getCreatebutton();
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
	public void VerifyNewadministratorregistrationstring() throws Exception {
		setTestDesc("Verify that Newadministratorregistrationstring page is displayed");
		softassert = new SoftAssert();
		homePage.getCreatebutton().click();
		logger.info("Clicked on Newadministratorregistrationstring button....");
		UIControl CreateNewbuttonString = homePage.Newadministratorregistrationstring();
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
	public void Verifynewadministratorstring() throws Exception {
		setTestDesc("Verify that newadministratorstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on newadministratorstring button....");
		UIControl CreateNewbuttonString = homePage.newadministratorstring();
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
	public void VerifyAdministratorIDstring() throws Exception {
		setTestDesc("Verify that AdministratorIDstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on AdministratorIDstring button....");
		UIControl CreateNewbuttonString = homePage.AdministratorIDstring();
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
	public void VerifyAdministratornamestring1() throws Exception {
		setTestDesc("Verify that Administratornamestring1 page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Administratornamestring1 button....");
		UIControl CreateNewbuttonString = homePage.Administratornamestring1();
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
	public void Verifyemailaddressstring1() throws Exception {
		setTestDesc("Verify that emailaddressstring1 page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on emailaddressstring1 button....");
		UIControl CreateNewbuttonString = homePage.emailaddressstring1();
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
	public void VerifyRetypestring() throws Exception {
		setTestDesc("Verify that Retypestring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Retypestring button....");
		UIControl CreateNewbuttonString = homePage.Retypestring();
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
	public void Verifyregionstring1() throws Exception {
		setTestDesc("Verify that regionstring1 page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on regionstring1 button....");
		UIControl CreateNewbuttonString = homePage.regionstring1();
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
	public void VerifyLockcontrolstring() throws Exception {
		setTestDesc("Verify that Lockcontrolstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Lockcontrolstring button....");
		UIControl CreateNewbuttonString = homePage.Lockcontrolstring();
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
	public void Verifyadministrationpermissionsstring() throws Exception {
		setTestDesc("Verify that administrationpermissionsstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on administrationpermissionsstring button....");
		UIControl CreateNewbuttonString = homePage.administrationpermissionsstring();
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
	public void Verifyprivilegedadministrationstring() throws Exception {
		setTestDesc("Verify that privilegedadministrationstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on privilegedadministrationstring button....");
		UIControl CreateNewbuttonString = homePage.privilegedadministrationstring();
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
	public void Verifysetadministratorprivilegesstring() throws Exception {
		setTestDesc("Verify that setadministratorprivilegesstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on setadministratorprivilegesstring button....");
		UIControl CreateNewbuttonString = homePage.setadministratorprivilegesstring();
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
	public void Verifydeletingproductkeystring() throws Exception {
		setTestDesc("Verify that deletingproductkeystring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on deletingproductkeystring button....");
		UIControl CreateNewbuttonString = homePage.deletingproductkeystring();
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
	public void VerifyDealeraccountstring() throws Exception {
		setTestDesc("Verify that Dealeraccountstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Dealeraccountstring button....");
		UIControl CreateNewbuttonString = homePage.Dealeraccountstring();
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
	public void Verifyspecialusersstring() throws Exception {
		setTestDesc("Verify that specialusersstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on specialusersstring button....");
		UIControl CreateNewbuttonString = homePage.specialusersstring();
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
	public void VerifySystemDataUserstring() throws Exception {
		setTestDesc("Verify that SystemDataUserstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on SystemDataUserstring button....");
		UIControl CreateNewbuttonString = homePage.SystemDataUserstring();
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
	public void VerifyUnlockUserstring() throws Exception {
		setTestDesc("Verify that UnlockUserstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on UnlockUserstring button....");
		UIControl CreateNewbuttonString = homePage.UnlockUserstring();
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
	public void VerifySpeedCTOUserstring() throws Exception {
		setTestDesc("Verify that SpeedCTOUserstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on SpeedCTOUserstring button....");
		UIControl CreateNewbuttonString = homePage.SpeedCTOUserstring();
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
	public void VerifyPasswordResetUserstring() throws Exception {
		setTestDesc("Verify that PasswordResetUserstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on PasswordResetUserstring button....");
		UIControl CreateNewbuttonString = homePage.PasswordResetUserstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("PasswordResetUserstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("PasswordResetUserstring"))) {
			test.log(LogStatus.PASS, "The PasswordResetUserstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The PasswordResetUserstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The PasswordResetUserstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
		homePage.getCancelButton().click();
		softassert.assertAll();
	}

	@Test(priority = 33, groups = { "StringVerification", "UI" })
	public void VerifyAttributeDisplayFrmActiondropdownIsDisplayed() throws Exception {
		setTestDesc("Verify Attribute Display From the Action dropd-own Is Displayed");
		softassert = new SoftAssert();
		WebElement dropDown = homePage.getDropDown().getRawWebElement();
		Select select = new Select(dropDown);
		select.selectByVisibleText("属性表示");
		logger.info("The attribute displayed page is opened");
		UIControl adminPrivillageString = homePage.AdminPrivillageClosseString();
		softassert.assertEquals(adminPrivillageString.getAttribute("value"), getLocalizedMessage("close"));
		if (adminPrivillageString.getAttribute("value").equals(getLocalizedMessage("close"))) {
			test.log(LogStatus.PASS,
					"The close button string is match : " + adminPrivillageString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL,
					"The close button string is not match : " + adminPrivillageString.getAttribute("value"));
		}
		logger.info("The close button string is : " + adminPrivillageString.getAttribute("value"));

		homePage.AdminPrivillageClosseString().click();
		softassert.assertAll();
	}

	@Test(priority = 34, groups = { "StringVerification", "UI" })
	public void VerifyChangesFrmActiondropdownIsDisplayed() throws Exception {
		setTestDesc("Verify Changes From the Action dropd-own Is Displayed");
		softassert = new SoftAssert();
		WebElement dropDown = homePage.getDropDown().getRawWebElement();
		Select select = new Select(dropDown);
		select.selectByVisibleText("変更");
		logger.info("The change page is opened");

		UIControl updateString = homePage.updatebtnString();
		softassert.assertEquals(updateString.getAttribute("value"), getLocalizedMessage("updatebtnString"));
		if (updateString.getAttribute("value").equals(getLocalizedMessage("updatebtnString"))) {
			test.log(LogStatus.PASS, "The update button string is match : " + updateString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The update button string is not match : " + updateString.getAttribute("value"));
		}
		homePage.updatebtnString().click();
		softassert.assertAll();
	}

	@Test(priority = 35, groups = { "StringVerification", "UI" })
	public void VerifyCreateNewPage() throws Exception {
		setTestDesc("Verify that create new page is displayed");
		softassert = new SoftAssert();
		homePage.getCreatebutton().click();
		logger.info("Clicked on create new button....");
		UIControl CreateNewbuttonString = homePage.getCreateNewbutton();
		softassert.assertEquals(CreateNewbuttonString.getAttribute("value"), getLocalizedMessage("CreateNew"));
		if (CreateNewbuttonString.getAttribute("value").equals(getLocalizedMessage("CreateNew"))) {
			test.log(LogStatus.PASS,
					"The create new button's string is match : " + CreateNewbuttonString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL,
					"The create new button's string is not match : " + CreateNewbuttonString.getAttribute("value"));
		}
		logger.info("The create new button's string is : " + CreateNewbuttonString.getAttribute("value"));
		homePage.getCancelButton().click();
		softassert.assertAll();
	}

	@Test(priority = 36, groups = { "StringVerification", "UI" })
	public void VerifyCancelbuttone() throws Exception {
		setTestDesc("Verify that cancel button is displayed from create new page ");
		softassert = new SoftAssert();
		homePage.getCreatebutton().click();
		logger.info("Clicked on create new button....");
		UIControl CancelButtonString = homePage.getCancelButton();
		softassert.assertEquals(CancelButtonString.getText(), getLocalizedMessage("Cancelbutton"));
		if (CancelButtonString.getText().equals(getLocalizedMessage("Cancelbutton"))) {
			test.log(LogStatus.PASS, "The Cancel button's string is match : " + CancelButtonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Cancel button's string is not match : " + CancelButtonString.getText());
		}
		logger.info("The create new button's string is : " + CancelButtonString.getText());
		homePage.getCancelButton().click();
		softassert.assertAll();
	}

	@Test(priority = 37, groups = { "StringVerification", "UI" })
	public void VerifyuserTabStringIsDisplayed1() throws Exception {
		setTestDesc("Verify that user tab String is displayed");
		softassert = new SoftAssert();
		UIControl usertabString = homePage.getuserTab();
		softassert.assertEquals(usertabString.getText(), getLocalizedMessage("userTabString"));
		if (usertabString.getText().equals(getLocalizedMessage("userTabString"))) {
			test.log(LogStatus.PASS, "The user tab string is match : " + usertabString.getText());
		} else {
			test.log(LogStatus.FAIL, "The user tab string is not match : " + usertabString.getText());
		}
		logger.info("The user tab  String  is : " + usertabString.getText());
		homePage.getuserTab().click();
		softassert.assertAll();
	}

	@Test(priority = 38, groups = { "StringVerification", "UI" })
	public void VerifyUserIDIsDisplayed() throws Exception {
		setTestDesc("Verify that table header User ID's String is displayed");
		softassert = new SoftAssert();
		UIControl UserIDString = homePage.getUserID();
		softassert.assertEquals(UserIDString.getText(), getLocalizedMessage("UserID"));
		if (UserIDString.getText().equals(getLocalizedMessage("UserID"))) {
			test.log(LogStatus.PASS, "The table header User ID's string is match : " + UserIDString.getText());
		} else {
			test.log(LogStatus.FAIL, "The table header User ID's string is not match : " + UserIDString.getText());
		}
		logger.info("The table header User ID's string  is : " + UserIDString.getText());
		softassert.assertAll();
	}

	@Test(priority = 39, groups = { "StringVerification", "UI" })
	public void VerifyName1IsDisplayed() throws Exception {
		setTestDesc("Verify that table header name1's string is displayed");
		softassert = new SoftAssert();
		UIControl Name1String = homePage.getName1();
		softassert.assertEquals(Name1String.getText(), getLocalizedMessage("name1"));
		if (Name1String.getText().equals(getLocalizedMessage("name1"))) {
			test.log(LogStatus.PASS, "The table header name1's string is match : " + Name1String.getText());
		} else {
			test.log(LogStatus.FAIL, "The table header name1's string is not match : " + Name1String.getText());
		}
		logger.info("The table header name1's string is : " + Name1String.getText());
		softassert.assertAll();
	}

	@Test(priority = 40, groups = { "StringVerification", "UI" })
	public void VerifyemailAddress1IsDisplayed() throws Exception {
		setTestDesc("Verify that table header emailaddress1's string is displayed");
		softassert = new SoftAssert();
		UIControl emailAddress1String = homePage.getemailAddress1();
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

	@Test(priority = 41, groups = { "StringVerification", "UI" })
	public void VerifyUserTypeIsDisplayed() throws Exception {
		setTestDesc("Verify that table header UserType string is displayed");
		softassert = new SoftAssert();
		UIControl UserTypeString = homePage.getUserType();
		softassert.assertEquals(UserTypeString.getText(), getLocalizedMessage("starUsertype"));
		if (UserTypeString.getText().equals(getLocalizedMessage("starUsertype"))) {
			test.log(LogStatus.PASS, "The table header UserType string is match : " + UserTypeString.getText());
		} else {
			test.log(LogStatus.FAIL, "The table header UserType string is not match : " + UserTypeString.getText());
		}
		logger.info("The table header UserType string is : " + UserTypeString.getText());
		softassert.assertAll();
	}

	@Test(priority = 42, groups = { "StringVerification", "UI" })
	public void VerifyAction1IsDisplayed() throws Exception {
		setTestDesc("Verify that table header action1's string is displayed");
		softassert = new SoftAssert();
		UIControl Action1String = homePage.getAction1();
		softassert.assertEquals(Action1String.getText(), getLocalizedMessage("action1"));
		if (Action1String.getText().equals(getLocalizedMessage("action1"))) {
			test.log(LogStatus.PASS, "The table header action1's string is match : " + Action1String.getText());
		} else {
			test.log(LogStatus.FAIL, "The table header action1's string is not match : " + Action1String.getText());
		}
		logger.info("The table header action1's string is : " + Action1String.getText());
		softassert.assertAll();
	}

	@Test(priority = 43, groups = { "StringVerification", "UI" })
	public void VerifyCreatebtn1IsDisplayed() throws Exception {
		setTestDesc("Verify that create button's string is displayed");
		softassert = new SoftAssert();
		UIControl Createbutton1String = homePage.getCreatebutton1();
		softassert.assertEquals(Createbutton1String.getText(), getLocalizedMessage("CreateNew1"));
		if (Createbutton1String.getText().equals(getLocalizedMessage("CreateNew1"))) {
			test.log(LogStatus.PASS, "The create1 button's string is match : " + Createbutton1String.getText());
		} else {
			test.log(LogStatus.FAIL, "The create1 button's string is not match : " + Createbutton1String.getText());
		}
		logger.info("The create1 button's string is : " + Createbutton1String.getText());
		softassert.assertAll();
	}

	@Test(priority = 44, groups = { "StringVerification", "UI" })
	public void VerifyCreateNewPage1() throws Exception {
		setTestDesc("Verify that create new page is displayed");
		softassert = new SoftAssert();
		homePage.getCreatebutton1().click();
		logger.info("Clicked on create new button....");
		UIControl CreateNewbutton1String = homePage.getCreateNewbutton1();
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

	@Test(priority = 45, groups = { "StringVerification", "UI" })
	public void VerifyCancelbutton1() throws Exception {
		setTestDesc("Verify that cancel button is displayed from create new page ");
		softassert = new SoftAssert();
		logger.info("Clicked on create new button....");
		UIControl CancelButton1String = homePage.getCancelButton1();
		softassert.assertEquals(CancelButton1String.getText(), getLocalizedMessage("Cancelbutton1"));
		if (CancelButton1String.getText().equals(getLocalizedMessage("Cancelbutton1"))) {
			test.log(LogStatus.PASS, "The Cancel button1's string is match : " + CancelButton1String.getText());
		} else {
			test.log(LogStatus.FAIL, "The Cancel button1's string is not match : " + CancelButton1String.getText());
		}
		logger.info("The create new button's string is : " + CancelButton1String.getText());
		homePage.getCancelButton1().click();
		softassert.assertAll();
	}

	@Test(priority = 46, groups = { "StringVerification", "UI" })
	public void VerifyNewuserregistrationstring() throws Exception {
		setTestDesc("Verify that Newuserregistrationstring page is displayed");
		softassert = new SoftAssert();
		homePage.getCreatebutton1().click();
		softassert = new SoftAssert();
		logger.info("Clicked on Newuserregistrationstring button....");
		UIControl CreateNewbuttonString = homePage.Newuserregistrationstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("Newuserregistrationstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("Newuserregistrationstring"))) {
			test.log(LogStatus.PASS, "The Newuserregistrationstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Newuserregistrationstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Newuserregistrationstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 47, groups = { "StringVerification", "UI" })
	public void Verifynewuseryouwanttocreatestring() throws Exception {
		setTestDesc("Verify that newuseryouwanttocreatestring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on newuseryouwanttocreatestring button....");
		UIControl CreateNewbuttonString = homePage.newuseryouwanttocreatestring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("newuseryouwanttocreatestring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("newuseryouwanttocreatestring"))) {
			test.log(LogStatus.PASS, "The newuseryouwanttocreatestring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The newuseryouwanttocreatestring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The newuseryouwanttocreatestring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 48, groups = { "StringVerification", "UI" })
	public void VerifyUsertypestring() throws Exception {
		setTestDesc("Verify that Usertypestring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Usertypestring button....");
		UIControl CreateNewbuttonString = homePage.Usertypestring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("UsertypString"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("UsertypString"))) {
			test.log(LogStatus.PASS, "The Usertypestring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Usertypestring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Usertypestring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 49, groups = { "StringVerification", "UI" })
	public void Verifyregisterandfillstring() throws Exception {
		setTestDesc("Verify that registerandfillstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on registerandfillstring button....");
		String expected = "ユーザを新規に登録してください。\r\n" + "下記のすべての項目に入力してください。";
		WebElement element = getDriver().findElement(By.xpath("//*[@id=\"content\"]/form/div[1]/p[3]"));
		String actual = element.getText();
		String normalizedActual = actual.replaceAll("\\s+", " ").trim();
		String normalizedExpected = expected.replaceAll("\\s+", " ").trim();

		Assert.assertEquals(normalizedActual, normalizedExpected);
	}

	@Test(priority = 50, groups = { "StringVerification", "UI" })
	public void VerifyUseIDstring() throws Exception {
		setTestDesc("Verify that UseIDstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on UseIDstring button....");
		UIControl CreateNewbuttonString = homePage.UseIDstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("UseIDstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("UseIDstring"))) {
			test.log(LogStatus.PASS, "The UseIDstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The UseIDstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The UseIDstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 51, groups = { "StringVerification", "UI" })
	public void VerifyUsernamestring() throws Exception {
		setTestDesc("Verify that Usernamestring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Usernamestring button....");
		UIControl CreateNewbuttonString = homePage.Usernamestring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("Usernamestring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("Usernamestring"))) {
			test.log(LogStatus.PASS, "The Usernamestring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Usernamestring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Usernamestring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 52, groups = { "StringVerification", "UI" })
	public void Verifypasswordstring() throws Exception {
		setTestDesc("Verify that passwordstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on passwordstring button....");
		UIControl CreateNewbuttonString = homePage.passwordstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("passwordstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("passwordstring"))) {
			test.log(LogStatus.PASS, "The passwordstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The passwordstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The passwordstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}

	@Test(priority = 53, groups = { "StringVerification", "UI" })
	public void VerifyReenterpasswordstring() throws Exception {
		setTestDesc("Verify that Reenterpasswordstring page is displayed");
		softassert = new SoftAssert();
		logger.info("Clicked on Reenterpasswordstring button....");
		UIControl CreateNewbuttonString = homePage.Reenterpasswordstring();
		softassert.assertEquals(CreateNewbuttonString.getText(), getLocalizedMessage("Reenterpasswordstring"));
		if (CreateNewbuttonString.getText().equals(getLocalizedMessage("Reenterpasswordstring"))) {
			test.log(LogStatus.PASS, "The Reenterpasswordstring is match : " + CreateNewbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Reenterpasswordstring is not match : " + CreateNewbuttonString.getText());
		}
		logger.info("The Reenterpasswordstring is : " + CreateNewbuttonString.getText());
		softassert.assertAll();
	}
	

	@Test(priority = 54, groups = { "StringVerification", "UI" })
	public void VerifyLockcontrol1string() throws Exception {
		setTestDesc("Verify that Lockcontrol1string page is displayed");
		softassert = new SoftAssert(); 
		logger.info("Clicked on Lockcontrol string button....");
		UIControl CreateNewbuttonString = homePage.Lockcontrol1string();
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
