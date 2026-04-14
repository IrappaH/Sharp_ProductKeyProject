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
import pages.LoginPage;
import pages.UserManagement;
import tests.InitialTestSetup;

public class TabSystem extends InitialTestSetup {
	private UserManagement homePage = null;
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
		homePage = loginPage.login();
		Thread.sleep(5000);			
	}	
	@Test(priority = 1, groups = { "StringVerification", "UI" })
	public void VerifySystemStringIsDisplayed() throws Exception {
		setTestDesc("Verify that System string is displayed");
		softassert = new SoftAssert();
		UIControl SystemString = homePage.getSystemMenu();		
		softassert.assertEquals(SystemString.getText(), getLocalizedMessage("SystemString"));
		if(SystemString.getText().equals(getLocalizedMessage("SystemString"))) {
			test.log(LogStatus.PASS, "The System menu's string is match : " + SystemString.getText());
		} else {
			test.log(LogStatus.FAIL, "The System menu's string is not match : " + SystemString.getText());
		}
		logger.info("The product Key menu's string is : " + SystemString.getText());	
		
		homePage.getSystemMenu().click();
		softassert.assertAll();
	}	
	@Test(priority = 2, groups = { "StringVerification", "UI" })
	public void VerifyLogDisplayStringIsDisplayed() throws Exception {
		setTestDesc("Verify that LogDisplay string is displayed");
		softassert = new SoftAssert();
		UIControl LogDisplayString = homePage.getLogDisplayString();		
		softassert.assertEquals(LogDisplayString.getText(), getLocalizedMessage("LogDisplayString"));
		if(LogDisplayString.getText().equals(getLocalizedMessage("LogDisplayString"))) {
			test.log(LogStatus.PASS, "The LogDisplayString is match : " + LogDisplayString.getText());
		} else {
			test.log(LogStatus.FAIL, "The LogDisplayString is not match : " + LogDisplayString.getText());
		}
		logger.info("The product Key menu's string is : " + LogDisplayString.getText());	
		softassert.assertAll();
	}
	@Test(priority = 3, groups = { "StringVerification", "UI" })
	public void VerifyallthefieldsStringIsDisplayed() throws Exception {
		setTestDesc("Verify that allthefields string is displayed");
		softassert = new SoftAssert();
		UIControl allthefieldsString = homePage.getallthefieldsString();		
		softassert.assertEquals(allthefieldsString.getText(), getLocalizedMessage("allthefieldsString"));
		if(allthefieldsString.getText().equals(getLocalizedMessage("allthefieldsString"))) {
			test.log(LogStatus.PASS, "The allthefieldsString is match : " + allthefieldsString.getText());
		} else {
			test.log(LogStatus.FAIL, "The allthefieldsString is not match : " + allthefieldsString.getText());
		}
		logger.info("The product Key menu's string is : " + allthefieldsString.getText());	
		softassert.assertAll();
	}
	@Test(priority = 4, groups = { "StringVerification", "UI" })
	public void VerifyregionStringIsDisplayed() throws Exception {
		setTestDesc("Verify that region string is displayed");
		softassert = new SoftAssert();
		UIControl regionString = homePage.getregionString();		
		softassert.assertEquals(regionString.getText(), getLocalizedMessage("regionString"));
		if(regionString.getText().equals(getLocalizedMessage("regionString"))) {
			test.log(LogStatus.PASS, "The regionString is match : " + regionString.getText());
		} else {
			test.log(LogStatus.FAIL, "The regionString is not match : " + regionString.getText());
		}
		logger.info("The product Key menu's string is : " + regionString.getText());	
		softassert.assertAll();
	}
	@Test(priority = 5, groups = { "StringVerification", "UI" })
	public void VerifyStartdateandtimeStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Startdateandtime string is displayed");
		softassert = new SoftAssert();
		UIControl StartdateandtimeString = homePage.getStartdateandtimeString();		
		softassert.assertEquals(StartdateandtimeString.getText(), getLocalizedMessage("StartdateandtimeString"));
		if(StartdateandtimeString.getText().equals(getLocalizedMessage("StartdateandtimeString"))) {
			test.log(LogStatus.PASS, "The StartdateandtimeString is match : " + StartdateandtimeString.getText());
		} else {
			test.log(LogStatus.FAIL, "The StartdateandtimeString is not match : " + StartdateandtimeString.getText());
		}
		logger.info("The StartdateandtimeString menu's string is : " + StartdateandtimeString.getText());	
		softassert.assertAll();
	}
	@Test(priority = 6, groups = { "StringVerification", "UI" })
	public void VerifyEnddateandtimeStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Enddateandtime string is displayed");
		softassert = new SoftAssert();
		UIControl EnddateandtimeString = homePage.getEnddateandtimeString();		
		softassert.assertEquals(EnddateandtimeString.getText(), getLocalizedMessage("EnddateandtimeString"));
		if(EnddateandtimeString.getText().equals(getLocalizedMessage("EnddateandtimeString"))) {
			test.log(LogStatus.PASS, "The EnddateandtimeString is match : " + EnddateandtimeString.getText());
		} else {
			test.log(LogStatus.FAIL, "The EnddateandtimeString is not match : " + EnddateandtimeString.getText());
		}
		logger.info("The EnddateandtimeString menu's string is : " + EnddateandtimeString.getText());	
		softassert.assertAll();
	}
	@Test(priority = 6, groups = { "StringVerification", "UI" })
	public void VerifyReportbuttonStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Reportbutton string is displayed");
		softassert = new SoftAssert();
		UIControl ReportbuttonString = homePage.getReportbuttonString();		
		softassert.assertEquals(ReportbuttonString.getText(), getLocalizedMessage("ReportbuttonString"));
		if(ReportbuttonString.getText().equals(getLocalizedMessage("ReportbuttonString"))) {
			test.log(LogStatus.PASS, "The ReportbuttonString is match : " + ReportbuttonString.getText());
		} else {
			test.log(LogStatus.FAIL, "The ReportbuttonString is not match : " + ReportbuttonString.getText());
		}
		logger.info("The ReportbuttonString menu's string is : " + ReportbuttonString.getText());	
		softassert.assertAll();
	}	
	@Test(priority = 7, groups = { "StringVerification", "UI" })
	public void VerifyAdminEmailStringIsDisplayed() throws Exception {
		setTestDesc("Verify that AdminEmail string is displayed");
		softassert = new SoftAssert();
		UIControl AdminEmailString = homePage.getAdminEmailString();		
		softassert.assertEquals(AdminEmailString.getText(), getLocalizedMessage("AdminEmailString"));
		if(AdminEmailString.getText().equals(getLocalizedMessage("AdminEmailString"))) {
			test.log(LogStatus.PASS, "The AdminEmailString is match : " + AdminEmailString.getText());
		} else {
			test.log(LogStatus.FAIL, "The AdminEmailString is not match : " + AdminEmailString.getText());
		}
		logger.info("The AdminEmailString menu's string is : " + AdminEmailString.getText());
		homePage.getAdminEmailString().click();
		softassert.assertAll();
	}
	@Test(priority = 8, groups = { "StringVerification", "UI" })
	public void VerifyEmailEmailallthefieldsStringStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Emailallthefields string is displayed");
		softassert = new SoftAssert();
		UIControl EmailallthefieldsString = homePage.getEmailallthefieldsString();		
		softassert.assertEquals(EmailallthefieldsString.getText(), getLocalizedMessage("EmailallthefieldsString"));
		if(EmailallthefieldsString.getText().equals(getLocalizedMessage("EmailallthefieldsString"))) {
			test.log(LogStatus.PASS, "The EmailallthefieldsString is match : " + EmailallthefieldsString.getText());
		} else {
			test.log(LogStatus.FAIL, "The EmailallthefieldsString is not match : " + EmailallthefieldsString.getText());
		}
		logger.info("The EmailallthefieldsString menu's string is : " + EmailallthefieldsString.getText());
		softassert.assertAll();
	}
	@Test(priority = 9, groups = { "StringVerification", "UI" })
	public void VerifyAdministratornameStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Administratorname string is displayed");
		softassert = new SoftAssert();
		UIControl AdministratornameString = homePage.getAdministratornameString();		
		softassert.assertEquals(AdministratornameString.getText(), getLocalizedMessage("AdministratornameString"));
		if(AdministratornameString.getText().equals(getLocalizedMessage("AdministratornameString"))) {
			test.log(LogStatus.PASS, "The AdministratornameString is match : " + AdministratornameString.getText());
		} else {
			test.log(LogStatus.FAIL, "The AdministratornameString is not match : " + AdministratornameString.getText());
		}
		logger.info("The AdministratornameString menu's string is : " + AdministratornameString.getText());
		softassert.assertAll();
	}
	@Test(priority = 10, groups = { "StringVerification", "UI" })
	public void VerifyemailaddressStringIsDisplayed() throws Exception {
		setTestDesc("Verify that emailaddress string is displayed");
		softassert = new SoftAssert();
		UIControl emailaddressString = homePage.getemailaddressString();		
		softassert.assertEquals(emailaddressString.getText(), getLocalizedMessage("emailaddressString"));
		if(emailaddressString.getText().equals(getLocalizedMessage("emailaddressString"))) {
			test.log(LogStatus.PASS, "The emailaddressString is match : " + emailaddressString.getText());
		} else {
			test.log(LogStatus.FAIL, "The emailaddressString is not match : " + emailaddressString.getText());
		}
		logger.info("The emailaddressString menu's string is : " + emailaddressString.getText());
		softassert.assertAll();
	}
	@Test(priority = 11, groups = { "StringVerification", "UI" })
	public void VerifyCcemailaddressStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Ccemailaddress string is displayed");
		softassert = new SoftAssert();
		UIControl CcemailaddressString = homePage.getCcemailaddressString();		
		softassert.assertEquals(CcemailaddressString.getText(), getLocalizedMessage("CcemailaddressString"));
		if(CcemailaddressString.getText().equals(getLocalizedMessage("CcemailaddressString"))) {
			test.log(LogStatus.PASS, "The CcemailaddressString is match : " + CcemailaddressString.getText());
		} else {
			test.log(LogStatus.FAIL, "The CcemailaddressString is not match : " + CcemailaddressString.getText());
		}
		logger.info("The CcemailaddressString menu's string is : " + CcemailaddressString.getText());
		softassert.assertAll();
	}
	@Test(priority = 12, groups = { "StringVerification", "UI" })
	public void VerifyBccemailaddressStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Bccemailaddress string is displayed");
		softassert = new SoftAssert();
		UIControl BccemailaddressString = homePage.getBccemailaddressString();		
		softassert.assertEquals(BccemailaddressString.getText(), getLocalizedMessage("BccemailaddressString"));
		if(BccemailaddressString.getText().equals(getLocalizedMessage("BccemailaddressString"))) {
			test.log(LogStatus.PASS, "The BccemailaddressString is match : " + BccemailaddressString.getText());
		} else {
			test.log(LogStatus.FAIL, "The BccemailaddressString is not match : " + BccemailaddressString.getText());
		}
		logger.info("The BccemailaddressString menu's string is : " + BccemailaddressString.getText());
		softassert.assertAll();
	}
	@Test(priority = 13, groups = { "StringVerification", "UI" })
	public void VerifyUpdateStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Update string is displayed");
		softassert = new SoftAssert();
		UIControl UpdateString = homePage.getUpdateString();		
		softassert.assertEquals(UpdateString.getAttribute("value"), getLocalizedMessage("UpdateString"));
		if(UpdateString.getText().equals(getLocalizedMessage("UpdateString"))) {
			test.log(LogStatus.PASS, "The UpdateString is match : " + UpdateString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The UpdateString is not match : " + UpdateString.getAttribute("value"));
		}
		logger.info("The UpdateString menu's string is : " + UpdateString.getAttribute("value"));
		softassert.assertAll();
	}	
	@Test(priority = 14, groups = { "StringVerification", "UI" })
	public void VerifysettingStringIsDisplayed() throws Exception {
		setTestDesc("Verify that setting string is displayed");
		softassert = new SoftAssert();
		UIControl settingString = homePage.getsettingString();		
		softassert.assertEquals(settingString.getText(), getLocalizedMessage("settingString"));
		if(settingString.getText().equals(getLocalizedMessage("settingString"))) {
			test.log(LogStatus.PASS, "The settingString is match : " + settingString.getText());
		} else {
			test.log(LogStatus.FAIL, "The settingString is not match : " + settingString.getText());
		}
		logger.info("The settingString menu's string is : " + settingString.getText());
		homePage.getsettingString().click();
		softassert.assertAll();
	}	
	@Test(priority = 15, groups = { "StringVerification", "UI" })
	public void VerifysettingallthefieldsStringIsDisplayed() throws Exception {
		setTestDesc("Verify that settingallthefields string is displayed");
		softassert = new SoftAssert();
		UIControl settingallthefieldsString = homePage.getsettingallthefieldsString();		
		softassert.assertEquals(settingallthefieldsString.getText(), getLocalizedMessage("settingallthefieldsString"));
		if(settingallthefieldsString.getText().equals(getLocalizedMessage("settingallthefieldsString"))) {
			test.log(LogStatus.PASS, "The settingallthefieldsString is match : " + settingallthefieldsString.getText());
		} else {
			test.log(LogStatus.FAIL, "The settingallthefieldsString is not match : " + settingallthefieldsString.getText());
		}
		logger.info("The settingallthefieldsString menu's string is : " + settingallthefieldsString.getText());
		softassert.assertAll();
	}
	@Test(priority = 16, groups = { "StringVerification", "UI" })
	public void VerifyMaximumpasswordattemptsStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Maximumpasswordattempts string is displayed");
		softassert = new SoftAssert();
		UIControl MaximumpasswordattemptsString = homePage.getMaximumpasswordattemptsString();		
		softassert.assertEquals(MaximumpasswordattemptsString.getText(), getLocalizedMessage("MaximumpasswordattemptsString"));
		if(MaximumpasswordattemptsString.getText().equals(getLocalizedMessage("MaximumpasswordattemptsString"))) {
			test.log(LogStatus.PASS, "The MaximumpasswordattemptsString is match : " + MaximumpasswordattemptsString.getText());
		} else {
			test.log(LogStatus.FAIL, "The MaximumpasswordattemptsString is not match : " + MaximumpasswordattemptsString.getText());
		}
		logger.info("The MaximumpasswordattemptsString menu's string is : " + MaximumpasswordattemptsString.getText());
		softassert.assertAll();
	}
	@Test(priority = 17, groups = { "StringVerification", "UI" })
	public void VerifyNextFeatureIDStringIsDisplayed() throws Exception {
		setTestDesc("Verify that NextFeatureID string is displayed");
		softassert = new SoftAssert();
		UIControl NextFeatureIDString = homePage.getNextFeatureIDString();		
		softassert.assertEquals(NextFeatureIDString.getText(), getLocalizedMessage("NextFeatureIDString"));
		if(NextFeatureIDString.getText().equals(getLocalizedMessage("NextFeatureIDString"))) {
			test.log(LogStatus.PASS, "The NextFeatureIDString is match : " + NextFeatureIDString.getText());
		} else {
			test.log(LogStatus.FAIL, "The NextFeatureIDString is not match : " + NextFeatureIDString.getText());
		}
		logger.info("The NextFeatureIDString menu's string is : " + NextFeatureIDString.getText());
		softassert.assertAll();
	}
	@Test(priority = 18, groups = { "StringVerification", "UI" })
	public void VerifyBulkdeleteundeliveredkeysStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Bulkdeleteundeliveredkeys string is displayed");
		softassert = new SoftAssert();
		UIControl BulkdeleteundeliveredkeysString = homePage.getBulkdeleteundeliveredkeysString();		
		softassert.assertEquals(BulkdeleteundeliveredkeysString.getText(), getLocalizedMessage("BulkdeleteundeliveredkeysString"));
		if(BulkdeleteundeliveredkeysString.getText().equals(getLocalizedMessage("BulkdeleteundeliveredkeysString"))) {
			test.log(LogStatus.PASS, "The BulkdeleteundeliveredkeysString is match : " + BulkdeleteundeliveredkeysString.getText());
		} else {
			test.log(LogStatus.FAIL, "The BulkdeleteundeliveredkeysString is not match : " + BulkdeleteundeliveredkeysString.getText());
		}
		logger.info("The BulkdeleteundeliveredkeysString menu's string is : " + BulkdeleteundeliveredkeysString.getText());
		softassert.assertAll();
	}
	@Test(priority = 19, groups = { "StringVerification", "UI" })
	public void VerifyUpdateString1IsDisplayed() throws Exception {
		setTestDesc("Verify that Update string is displayed");
		softassert = new SoftAssert();
		UIControl UpdateString1 = homePage.getUpdateString1();		
		softassert.assertEquals(UpdateString1.getText(), getLocalizedMessage("UpdateString1"));
		if(UpdateString1.getText().equals(getLocalizedMessage("UpdateString1"))) {
			test.log(LogStatus.PASS, "The UpdateString1 is match : " + UpdateString1.getText());
		} else {
			test.log(LogStatus.FAIL, "The UpdateString1 is not match : " + UpdateString1.getText());
		}
		logger.info("The UpdateString1 menu's string is : " + UpdateString1.getText());
		softassert.assertAll();
	}
	@Test(priority = 20, groups = { "StringVerification", "UI" })
	public void VerifyserviceStringIsDisplayed() throws Exception {
		setTestDesc("Verify that service string is displayed");
		softassert = new SoftAssert();
		UIControl serviceString = homePage.getserviceString();		
		softassert.assertEquals(serviceString.getText(), getLocalizedMessage("serviceString"));
		if(serviceString.getText().equals(getLocalizedMessage("serviceString"))) {
			test.log(LogStatus.PASS, "The serviceString is match : " + serviceString.getText());
		} else {
			test.log(LogStatus.FAIL, "The serviceString is not match : " + serviceString.getText());
		}
		logger.info("The serviceString menu's string is : " + serviceString.getText());
		homePage.getserviceString().click();
		softassert.assertAll();
	}
	@Test(priority = 21, groups = { "StringVerification", "UI" })
	public void VerifyCurrentservicestatusStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Current service status string is displayed");
		softassert = new SoftAssert();
		UIControl CurrentservicestatusString = homePage.getCurrentservicestatusString();		
		softassert.assertEquals(CurrentservicestatusString.getText(), getLocalizedMessage("CurrentservicestatusString"));
		if(CurrentservicestatusString.getText().equals(getLocalizedMessage("CurrentservicestatusString"))) {
			test.log(LogStatus.PASS, "The CurrentservicestatusString is match : " + CurrentservicestatusString.getText());
		} else {
			test.log(LogStatus.FAIL, "The CurrentservicestatusString is not match : " + CurrentservicestatusString.getText());
		}
		logger.info("The CurrentservicestatusString menu's string is : " + CurrentservicestatusString.getText());
		softassert.assertAll();
	}
	@Test(priority = 22, groups = { "StringVerification", "UI" })
	public void VerifyUpdateString2IsDisplayed() throws Exception {
		setTestDesc("Verify that Update string is displayed");
		softassert = new SoftAssert();
		UIControl UpdateString2 = homePage.getUpdateString2();		
		softassert.assertEquals(UpdateString2.getText(), getLocalizedMessage("UpdateString2"));
		if(UpdateString2.getText().equals(getLocalizedMessage("UpdateString2"))) {
			test.log(LogStatus.PASS, "The UpdateString2 is match : " + UpdateString2.getText());
		} else {
			test.log(LogStatus.FAIL, "The UpdateString2 is not match : " + UpdateString2.getText());
		}
		logger.info("The UpdateString2 menu's string is : " + UpdateString2.getText());
		softassert.assertAll();
	}	
	@Test(priority = 23, groups = { "StringVerification", "UI" })
	public void VerifyKeyManagementStringIsDisplayed() throws Exception {
		setTestDesc("Verify that KeyManagement string is displayed");
		softassert = new SoftAssert();
		UIControl KeyManagementString = homePage.getKeyManagementString();		
		softassert.assertEquals(KeyManagementString.getText(), getLocalizedMessage("KeyManagementString"));
		if(KeyManagementString.getText().equals(getLocalizedMessage("KeyManagementString"))) {
			test.log(LogStatus.PASS, "The KeyManagementString is match : " + KeyManagementString.getText());
		} else {
			test.log(LogStatus.FAIL, "The KeyManagementString is not match : " + KeyManagementString.getText());
		}
		logger.info("The KeyManagementString menu's string is : " + KeyManagementString.getText());
		homePage.getKeyManagementString().click();
		softassert.assertAll();
	}
	@Test(priority = 24, groups = { "StringVerification", "UI" })
	public void VerifysystemMFPModelIDStringIsDisplayed() throws Exception {
		setTestDesc("Verify that systemMFPModelID string is displayed");
		softassert = new SoftAssert();
		UIControl systemMFPModelIDString = homePage.getsystemMFPModelIDString();		
		softassert.assertEquals(systemMFPModelIDString.getText(), getLocalizedMessage("systemMFPModelIDString"));
		if(systemMFPModelIDString.getText().equals(getLocalizedMessage("systemMFPModelIDString"))) {
			test.log(LogStatus.PASS, "The systemMFPModelIDString is match : " + systemMFPModelIDString.getText());
		} else {
			test.log(LogStatus.FAIL, "The systemMFPModelIDString is not match : " + systemMFPModelIDString.getText());
		}
		logger.info("The systemMFPModelIDString menu's string is : " + systemMFPModelIDString.getText());
		softassert.assertAll();
	}
	@Test(priority = 25, groups = { "StringVerification", "UI" })
	public void VerifysystemMFPserialnumberStringIsDisplayed() throws Exception {
		setTestDesc("Verify that systemMFPserialnumber string is displayed");
		softassert = new SoftAssert();
		UIControl systemMFPserialnumberString = homePage.getsystemMFPserialnumberString();		
		softassert.assertEquals(systemMFPserialnumberString.getText(), getLocalizedMessage("systemMFPserialnumberString"));
		if(systemMFPserialnumberString.getText().equals(getLocalizedMessage("systemMFPserialnumberString"))) {
			test.log(LogStatus.PASS, "The systemMFPserialnumberString is match : " + systemMFPserialnumberString.getText());
		} else {
			test.log(LogStatus.FAIL, "The systemMFPserialnumberString is not match : " + systemMFPserialnumberString.getText());
		}
		logger.info("The systemMFPserialnumberString menu's string is : " + systemMFPserialnumberString.getText());
		softassert.assertAll();
	}
	@Test(priority = 26, groups = { "StringVerification", "UI" })
	public void VerifysystemMFPOptionIDStringIsDisplayed() throws Exception {
		setTestDesc("Verify that systemMFPOptionID string is displayed");
		softassert = new SoftAssert();
		UIControl systemMFPOptionIDString = homePage.getsystemMFPOptionIDString();		
		softassert.assertEquals(systemMFPOptionIDString.getText(), getLocalizedMessage("systemMFPOptionIDString"));
		if(systemMFPOptionIDString.getText().equals(getLocalizedMessage("systemMFPOptionIDString"))) {
			test.log(LogStatus.PASS, "The systemMFPOptionIDString is match : " + systemMFPOptionIDString.getText());
		} else {
			test.log(LogStatus.FAIL, "The systemMFPOptionIDString is not match : " + systemMFPOptionIDString.getText());
		}
		logger.info("The systemMFPOptionIDString menu's string is : " + systemMFPOptionIDString.getText());
		softassert.assertAll();
	}
	@Test(priority = 27, groups = { "StringVerification", "UI" })
	public void VerifysystemApplicationNumberStringIsDisplayed() throws Exception {
		setTestDesc("Verify that systemApplicationNumber string is displayed");
		softassert = new SoftAssert();
		UIControl systemApplicationNumberString = homePage.getsystemApplicationNumberString();		
		softassert.assertEquals(systemApplicationNumberString.getText(), getLocalizedMessage("systemApplicationNumberString"));
		if(systemApplicationNumberString.getText().equals(getLocalizedMessage("systemApplicationNumberString"))) {
			test.log(LogStatus.PASS, "The systemApplicationNumberString is match : " + systemApplicationNumberString.getText());
		} else {
			test.log(LogStatus.FAIL, "The systemApplicationNumberString is not match : " + systemApplicationNumberString.getText());
		}
		logger.info("The systemApplicationNumberString menu's string is : " + systemApplicationNumberString.getText());
		softassert.assertAll();
	}
	@Test(priority = 28, groups = { "StringVerification", "UI" })
	public void VerifysystemSearchStringIsDisplayed() throws Exception {
		setTestDesc("Verify that systemSearch string is displayed");
		softassert = new SoftAssert();
		UIControl systemSearchString = homePage.getsystemSearchString();		
		softassert.assertEquals(systemSearchString.getAttribute("value"), getLocalizedMessage("systemSearchString"));
		if(systemSearchString.getAttribute("value").equals(getLocalizedMessage("systemSearchString"))) {
			test.log(LogStatus.PASS, "The systemSearchString is match : " + systemSearchString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The systemSearchString is not match : " + systemSearchString.getAttribute("value"));
		}
		logger.info("The systemSearchString menu's string is : " + systemSearchString.getAttribute("value"));
		softassert.assertAll();
	}
	@Test(priority = 29, groups = { "StringVerification", "UI" })
	public void VerifysystemResetStringIsDisplayed() throws Exception {
		setTestDesc("Verify that systemReset string is displayed");
		softassert = new SoftAssert();
		UIControl systemResetString = homePage.getsystemResetString();		
		softassert.assertEquals(systemResetString.getAttribute("value"), getLocalizedMessage("systemResetString"));
		if(systemResetString.getAttribute("value").equals(getLocalizedMessage("systemResetString"))) {
			test.log(LogStatus.PASS, "The systemResetString is match : " + systemResetString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The systemResetString is not match : " + systemResetString.getAttribute("value"));
		}
		logger.info("The systemResetString menu's string is : " + systemResetString.getAttribute("value"));
		softassert.assertAll();
	}	
	@Test(priority = 30, groups = { "StringVerification", "UI" })
	public void VerifyMyAccountStringIsDisplayed() throws Exception {
		setTestDesc("Verify that MyAccount string is displayed");
		softassert = new SoftAssert();
		UIControl MyAccountString = homePage.getMyAccountString();		
		softassert.assertEquals(MyAccountString.getText(), getLocalizedMessage("MyAccountString"));
		if(MyAccountString.getText().equals(getLocalizedMessage("MyAccountString"))) {
			test.log(LogStatus.PASS, "The MyAccountString is match : " + MyAccountString.getText());
		} else {
			test.log(LogStatus.FAIL, "The MyAccountString is not match : " + MyAccountString.getText());
		}
		logger.info("The MyAccountString menu's string is : " + MyAccountString.getText());
		homePage.getMyAccountString().click();
		softassert.assertAll();
	}
	@Test(priority = 31, groups = { "StringVerification", "UI" })
	public void VerifyMyAccountUserIDStringIsDisplayed() throws Exception {
		setTestDesc("Verify that MyAccountUserID string is displayed");
		softassert = new SoftAssert();
		UIControl MyAccountUserIDString = homePage.getMyAccountUserIDString();		
		softassert.assertEquals(MyAccountUserIDString.getText(), getLocalizedMessage("MyAccountUserIDString"));
		if(MyAccountUserIDString.getText().equals(getLocalizedMessage("MyAccountUserIDString"))) {
			test.log(LogStatus.PASS, "The MyAccountUserIDString is match : " + MyAccountUserIDString.getText());
		} else {
			test.log(LogStatus.FAIL, "The MyAccountUserIDString is not match : " + MyAccountUserIDString.getText());
		}
		logger.info("The MyAccountUserIDString menu's string is : " + MyAccountUserIDString.getText());
		softassert.assertAll();
	}
	@Test(priority = 32, groups = { "StringVerification", "UI" })
	public void VerifyMyAccountUsernameStringIsDisplayed() throws Exception {
		setTestDesc("Verify that MyAccountUsername string is displayed");
		softassert = new SoftAssert();
		UIControl MyAccountUsernameString = homePage.getMyAccountUsernameString();		
		softassert.assertEquals(MyAccountUsernameString.getText(), getLocalizedMessage("MyAccountUsernameString"));
		if(MyAccountUsernameString.getText().equals(getLocalizedMessage("MyAccountUsernameString"))) {
			test.log(LogStatus.PASS, "The MyAccountUsernameString is match : " + MyAccountUsernameString.getText());
		} else {
			test.log(LogStatus.FAIL, "The MyAccountUsernameString is not match : " + MyAccountUsernameString.getText());
		}
		logger.info("The MyAccountUsernameString menu's string is : " + MyAccountUsernameString.getText());
		softassert.assertAll();
	}
	@Test(priority = 33, groups = { "StringVerification", "UI" })
	public void VerifyMyAccountemailaddressStringIsDisplayed() throws Exception {
		setTestDesc("Verify that MyAccountemailaddress string is displayed");
		softassert = new SoftAssert();
		UIControl MyAccountemailaddressString = homePage.getMyAccountemailaddressString();		
		softassert.assertEquals(MyAccountemailaddressString.getText(), getLocalizedMessage("MyAccountemailaddressString"));
		if(MyAccountemailaddressString.getText().equals(getLocalizedMessage("MyAccountemailaddressString"))) {
			test.log(LogStatus.PASS, "The MyAccountemailaddressString is match : " + MyAccountemailaddressString.getText());
		} else {
			test.log(LogStatus.FAIL, "The MyAccountemailaddressString is not match : " + MyAccountemailaddressString.getText());
		}
		logger.info("The MyAccountemailaddressString menu's string is : " + MyAccountemailaddressString.getText());
		softassert.assertAll();
	}
	@Test(priority = 34, groups = { "StringVerification", "UI" })
	public void VerifychangeyourpasswordStringIsDisplayed() throws Exception {
		setTestDesc("Verify that changeyourpassword string is displayed");
		softassert = new SoftAssert();
		UIControl changeyourpasswordString = homePage.getchangeyourpasswordString();		
		softassert.assertEquals(changeyourpasswordString.getText(), getLocalizedMessage("changeyourpasswordString"));
		if(changeyourpasswordString.getText().equals(getLocalizedMessage("changeyourpasswordString"))) {
			test.log(LogStatus.PASS, "The changeyourpasswordString is match : " + changeyourpasswordString.getText());
		} else {
			test.log(LogStatus.FAIL, "The changeyourpasswordString is not match : " + changeyourpasswordString.getText());
		}
		logger.info("The changeyourpasswordString menu's string is : " + changeyourpasswordString.getText());
		softassert.assertAll();
	}
	@Test(priority = 35, groups = { "StringVerification", "UI" })
	public void VerifyCurrentPasswordStringIsDisplayed() throws Exception {
		setTestDesc("Verify that CurrentPassword string is displayed");
		softassert = new SoftAssert();
		UIControl CurrentPasswordString = homePage.getCurrentPasswordString();		
		softassert.assertEquals(CurrentPasswordString.getText(), getLocalizedMessage("CurrentPasswordString"));
		if(CurrentPasswordString.getText().equals(getLocalizedMessage("CurrentPasswordString"))) {
			test.log(LogStatus.PASS, "The CurrentPasswordString is match : " + CurrentPasswordString.getText());
		} else {
			test.log(LogStatus.FAIL, "The CurrentPasswordString is not match : " + CurrentPasswordString.getText());
		}
		logger.info("The CurrentPasswordString menu's string is : " + CurrentPasswordString.getText());
		softassert.assertAll();
	}
	@Test(priority = 36, groups = { "StringVerification", "UI" })
	public void VerifyNewpasswordStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Newpassword string is displayed");
		softassert = new SoftAssert();
		UIControl NewpasswordString = homePage.getNewpasswordString();		
		softassert.assertEquals(NewpasswordString.getText(), getLocalizedMessage("NewpasswordString"));
		if(NewpasswordString.getText().equals(getLocalizedMessage("NewpasswordString"))) {
			test.log(LogStatus.PASS, "The NewpasswordString is match : " + NewpasswordString.getText());
		} else {
			test.log(LogStatus.FAIL, "The NewpasswordString is not match : " + NewpasswordString.getText());
		}
		logger.info("The NewpasswordString menu's string is : " + NewpasswordString.getText());
		softassert.assertAll();
	}
	@Test(priority = 37, groups = { "StringVerification", "UI" })
	public void VerifyReenternewpasswordStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Reenternewpassword string is displayed");
		softassert = new SoftAssert();
		UIControl ReenternewpasswordString = homePage.getReenternewpasswordString();		
		softassert.assertEquals(ReenternewpasswordString.getText(), getLocalizedMessage("ReenternewpasswordString"));
		if(ReenternewpasswordString.getText().equals(getLocalizedMessage("ReenternewpasswordString"))) {
			test.log(LogStatus.PASS, "The ReenternewpasswordString is match : " + ReenternewpasswordString.getText());
		} else {
			test.log(LogStatus.FAIL, "The ReenternewpasswordString is not match : " + ReenternewpasswordString.getText());
		}
		logger.info("The ReenternewpasswordString menu's string is : " + ReenternewpasswordString.getText());
		softassert.assertAll();
	}
	@Test(priority = 38, groups = { "StringVerification", "UI" })
	public void VerifysychangeStringIsDisplayed() throws Exception {
		setTestDesc("Verify that change string is displayed");
		softassert = new SoftAssert();
		UIControl changeString = homePage.getchangeString();		
		softassert.assertEquals(changeString.getAttribute("value"), getLocalizedMessage("changeString"));
		if(changeString.getAttribute("value").equals(getLocalizedMessage("changeString"))) {
			test.log(LogStatus.PASS, "The changeString is match : " + changeString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The changeString is not match : " + changeString.getAttribute("value"));
		}
		logger.info("The changeString menu's string is : " + changeString.getAttribute("value"));
		softassert.assertAll();
	}	
	@Test(priority = 39, groups = { "StringVerification", "UI" })
	public void VerifycancelStringIsDisplayed() throws Exception {
		setTestDesc("Verify that cancel string is displayed");
		softassert = new SoftAssert();
		UIControl cancelString = homePage.getcancelString();		
		softassert.assertEquals(cancelString.getAttribute("value"), getLocalizedMessage("cancelString"));
		if(cancelString.getAttribute("value").equals(getLocalizedMessage("cancelString"))) {
			test.log(LogStatus.PASS, "The cancelString is match : " + cancelString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The cancelString is not match : " + cancelString.getAttribute("value"));
		}
		logger.info("The cancelString menu's string is : " + cancelString.getAttribute("value"));
		softassert.assertAll();
	}
}