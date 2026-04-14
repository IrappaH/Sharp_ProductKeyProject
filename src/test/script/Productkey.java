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
import tests.InitialTestSetup;

public class Productkey extends InitialTestSetup {
	private pages.UserManagement homePage = null;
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
	public void VerifyProductkeyStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Productkey menu's is string is displayed");
		softassert = new SoftAssert();
		UIControl productKeyString = homePage.getProductkeyMenu();		
		softassert.assertEquals(productKeyString.getText(), getLocalizedMessage("productKeyString"));
		if(productKeyString.getText().equals(getLocalizedMessage("productKeyString"))) {
			test.log(LogStatus.PASS, "The product Key menu's string is match : " + productKeyString.getText());
		} else {
			test.log(LogStatus.FAIL, "The product Key menu's string is not match : " + productKeyString.getText());
		}
		logger.info("The product Key menu's string is : " + productKeyString.getText());	
		
		homePage.getProductkeyMenu().click();
		softassert.assertAll();
	}
	
	@Test(priority = 2, groups = { "StringVerification", "UI" })
	public void VerifyUsermangMenuStringIsDisplayed() throws Exception {
		setTestDesc("Verify that User management menu's is string is displayed");
		softassert = new SoftAssert();
		UIControl UsermangString1 = homePage.getUsermangString();		
		softassert.assertEquals(UsermangString1.getText(), getLocalizedMessage("UsermangString1"));		
		if(UsermangString1.getText().equals(getLocalizedMessage("UsermangString1"))) {
			test.log(LogStatus.PASS, "The User management menu's string is match : " + UsermangString1.getText());
		} else {
			test.log(LogStatus.FAIL, "The User management menu's string is not match : " + UsermangString1.getText());
		}
		logger.info("The User management menu's string is : " + UsermangString1.getText());	
		softassert.assertAll();
	}
	@Test(priority = 3, groups = { "StringVerification", "UI" })
	public void VerifyModelOptionsMenuStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Model and Options menu string is displayed");
		softassert = new SoftAssert();
		UIControl ModelOptionsStringString1 = homePage.getProductModelAndOptionMenu();		
		softassert.assertEquals(ModelOptionsStringString1.getText(), getLocalizedMessage("ModelOptionsString1"));
		if(ModelOptionsStringString1.getText().equals(getLocalizedMessage("ModelOptionsString1"))) {
			test.log(LogStatus.PASS, "The Model and Options  menu's string is match : " + ModelOptionsStringString1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Model and Options  menu's string is not match : " + ModelOptionsStringString1.getText());
		}
		logger.info("The Model and Options menu's string is : " + ModelOptionsStringString1.getText());	
		softassert.assertAll();
	}
	@Test(priority = 4, groups = { "StringVerification", "UI" })
	public void VerifysystemMenuStringIsDisplayed() throws Exception {
		setTestDesc("Verify that system menu string is displayed");
		softassert = new SoftAssert();	
		UIControl systemStringString1 = homePage.getSystemMenu();		
		softassert.assertEquals(systemStringString1.getText(), getLocalizedMessage("systemString1"));
		if(systemStringString1.getText().equals(getLocalizedMessage("systemString1"))) {
			test.log(LogStatus.PASS, "The system menu's string is match : " + systemStringString1.getText());
		} else {
			test.log(LogStatus.FAIL, "The system menu's string is not match : " + systemStringString1.getText());
		}
		logger.info("The system menu's string is : " + systemStringString1.getText());		
		softassert.assertAll();
	}
	
	@Test(priority = 5, groups = { "StringVerification", "UI" })
	public void VerifyMyAccountStringIsDisplayed() throws Exception {
		setTestDesc("Verify that My Accountstring is displayed");
		softassert = new SoftAssert();
		UIControl MyAccountString1 = homePage.getMyAccountBtn();		
		softassert.assertEquals(MyAccountString1.getText(), getLocalizedMessage("MyAccountString1"));
		if(MyAccountString1.getText().equals(getLocalizedMessage("MyAccountString1"))) {
			test.log(LogStatus.PASS, "The My account menu's string is match : " + MyAccountString1.getText());
		} else {
			test.log(LogStatus.FAIL, "The My account menu's string is not match : " + MyAccountString1.getText());
		}
		logger.info("The My account string is : " + MyAccountString1.getText());		
		softassert.assertAll();
	}
	
	@Test(priority = 6, groups = { "StringVerification", "UI" })
	public void VerifyLogoutStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Logout String is displayed");
		softassert = new SoftAssert();
		UIControl LogoutString1 = homePage.getLogoutBtn();		
		softassert.assertEquals(LogoutString1.getText(), getLocalizedMessage("LogoutString1"));
		if(LogoutString1.getText().equals(getLocalizedMessage("LogoutString1"))) {
			test.log(LogStatus.PASS, "The Logout menu's string is match : " + LogoutString1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Logout menu's string is not match : " + LogoutString1.getText());
		}
		logger.info("The Logout String  is : " + LogoutString1.getText());		
		softassert.assertAll();
	}
	@Test(priority = 7, groups = { "StringVerification", "UI" })
	public void VerifyViewDeleteIsDisplayed() throws Exception {
		setTestDesc("Verify that ViewDelete String is displayed");
		softassert = new SoftAssert();
		UIControl ViewDeleteString = homePage.ViewDeleteString();		
		softassert.assertEquals(ViewDeleteString.getText(), getLocalizedMessage("ViewDeleteString"));
		if(ViewDeleteString.getText().equals(getLocalizedMessage("ViewDeleteString"))) {
			test.log(LogStatus.PASS, "The ViewDeleteString is match : " + ViewDeleteString.getText());
		} else {
			test.log(LogStatus.FAIL, "The ViewDeleteString is not match : " + ViewDeleteString.getText());
		}
		logger.info("The Logout String  is : " + ViewDeleteString.getText());		
		softassert.assertAll();
	}
	
	@Test(priority = 8, groups = { "StringVerification", "UI" })
	public void VerifyBulkissuingofproductkeysIsDisplayed() throws Exception {
		setTestDesc("Verify that Bulkissuingofproductkeys String is displayed");
		softassert = new SoftAssert();
		UIControl BulkissuingofproductkeysString = homePage.BulkissuingofproductkeysString();		
		softassert.assertEquals(BulkissuingofproductkeysString.getText(), getLocalizedMessage("BulkissuingofproductkeysString"));
		if(BulkissuingofproductkeysString.getText().equals(getLocalizedMessage("BulkissuingofproductkeysString"))) {
			test.log(LogStatus.PASS, "The BulkissuingofproductkeysString is match : " + BulkissuingofproductkeysString.getText());
		} else {
			test.log(LogStatus.FAIL, "The BulkissuingofproductkeysString is not match : " + BulkissuingofproductkeysString.getText());
		}
		logger.info("The Logout String  is : " + BulkissuingofproductkeysString.getText());		
		softassert.assertAll();
	}
	@Test(priority = 9, groups = { "StringVerification", "UI" })
	public void VerifyPleasefillinallthefieldsbelowIsDisplayed() throws Exception {
		setTestDesc("Verify that allthefields String is displayed");
		softassert = new SoftAssert();
		UIControl allthefieldsString1 = homePage.allthefieldsString1();		
		softassert.assertEquals(allthefieldsString1.getText(), getLocalizedMessage("allthefieldsString1"));
		if(allthefieldsString1.getText().equals(getLocalizedMessage("allthefieldsString1"))) {
			test.log(LogStatus.PASS, "The allthefieldsString1 is match : " + allthefieldsString1.getText());
		} else {
			test.log(LogStatus.FAIL, "The allthefieldsString1 is not match : " + allthefieldsString1.getText());
		}
		logger.info("The Logout String  is : " + allthefieldsString1.getText());		
		softassert.assertAll();
	}
	@Test(priority = 10, groups = { "StringVerification", "UI" })
	public void VerifyMFPmodelIDIsDisplayed() throws Exception {
		setTestDesc("Verify that MFPmodelID String is displayed");
		softassert = new SoftAssert();
		UIControl MFPmodelID = homePage.MFPmodelID();		
		softassert.assertEquals(MFPmodelID.getText(), getLocalizedMessage("MFPmodelID"));
		if(MFPmodelID.getText().equals(getLocalizedMessage("MFPmodelID"))) {
			test.log(LogStatus.PASS, "The MFPmodelID is match : " + MFPmodelID.getText());
		} else {
			test.log(LogStatus.FAIL, "The MFPmodelID is not match : " + MFPmodelID.getText());
		}
		logger.info("The Logout String  is : " + MFPmodelID.getText());		
		softassert.assertAll();
	}
	@Test(priority = 11, groups = { "StringVerification", "UI" })
	public void VerifyMFPserialnumberIsDisplayed() throws Exception {
		setTestDesc("Verify that MFPserialnumber String is displayed");
		softassert = new SoftAssert();
		UIControl MFPserialnumber = homePage.MFPserialnumber();		
		softassert.assertEquals(MFPserialnumber.getText(), getLocalizedMessage("MFPserialnumber"));
		if(MFPserialnumber.getText().equals(getLocalizedMessage("MFPserialnumber"))) {
			test.log(LogStatus.PASS, "The MFPserialnumber is match : " + MFPserialnumber.getText());
		} else {
			test.log(LogStatus.FAIL, "The MFPserialnumber is not match : " + MFPserialnumber.getText());
		}
		logger.info("The Logout String  is : " + MFPserialnumber.getText());		
		softassert.assertAll();
	}
	@Test(priority = 12, groups = { "StringVerification", "UI" })
	public void VerifyMFPOptionIDIsDisplayed() throws Exception {
		setTestDesc("Verify that MFPOptionID String is displayed");
		softassert = new SoftAssert();
		UIControl MFPOptionID = homePage.MFPOptionID();		
		softassert.assertEquals(MFPOptionID.getText(), getLocalizedMessage("MFPOptionID"));
		if(MFPOptionID.getText().equals(getLocalizedMessage("MFPOptionID"))) {
			test.log(LogStatus.PASS, "The MFPOptionID is match : " + MFPOptionID.getText());
		} else {
			test.log(LogStatus.FAIL, "The MFPOptionID is not match : " + MFPOptionID.getText());
		}
		logger.info("The Logout String  is : " + MFPOptionID.getText());		
		softassert.assertAll();
	}
	@Test(priority = 13, groups = { "StringVerification", "UI" })
	public void VerifyApplicationNumberIsDisplayed() throws Exception {
		setTestDesc("Verify that ApplicationNumber String is displayed");
		softassert = new SoftAssert();
		UIControl ApplicationNumber = homePage.ApplicationNumber();		
		softassert.assertEquals(ApplicationNumber.getText(), getLocalizedMessage("ApplicationNumber"));
		if(ApplicationNumber.getText().equals(getLocalizedMessage("ApplicationNumber"))) {
			test.log(LogStatus.PASS, "The ApplicationNumber is match : " + ApplicationNumber.getText());
		} else {
			test.log(LogStatus.FAIL, "The ApplicationNumber is not match : " + ApplicationNumber.getText());
		}
		logger.info("The Logout String  is : " + ApplicationNumber.getText());		
		softassert.assertAll();
	}
	@Test(priority = 14, groups = { "StringVerification", "UI" })
	public void VerifysearchIsDisplayed() throws Exception {
		setTestDesc("Verify that search String is displayed");
		softassert = new SoftAssert();
		   UIControl search = homePage.search();    

		    String actual = search.getAttribute("value");   // ✅ FIX HERE
		    String expected = getLocalizedMessage("search");

		    softassert.assertEquals(actual, expected);

		    if(actual.equals(expected)) {
		        test.log(LogStatus.PASS, "The search is match : " + actual);
		    } else {
		        test.log(LogStatus.FAIL, "The search is not match : " + actual);
		    }

		    logger.info("The Search String is : " + actual);    

		    softassert.assertAll();
	}
	@Test(priority = 15, groups = { "StringVerification", "UI" })
    public void VerifyresetIsDisplayed() throws Exception {
		setTestDesc("Verify that reset String is displayed");
		softassert = new SoftAssert();
		UIControl reset = homePage.reset();		
	    String actual = reset.getAttribute("value");   // ✅ FIX HERE
	    String expected = getLocalizedMessage("reset");

	    softassert.assertEquals(actual, expected);

	    if(actual.equals(expected)) {
	        test.log(LogStatus.PASS, "The reset is match : " + actual);
	    } else {
	        test.log(LogStatus.FAIL, "The reset is not match : " + actual);
	    }

	    logger.info("The reset String is : " + actual);    

	    softassert.assertAll();
	}
	@Test(priority = 16, groups = { "StringVerification", "UI" })
	public void VerifyBulkissuingofproductkey1sIsDisplayed() throws Exception {
		setTestDesc("Verify that Bulkissuingofproductkey1 String is displayed");
		softassert = new SoftAssert();
		homePage.BulkissuingofproductkeysString().click();
		UIControl BulkissuingofproductkeysString1 = homePage.BulkissuingofproductkeysString1();		
		softassert.assertEquals(BulkissuingofproductkeysString1.getText(), getLocalizedMessage("BulkissuingofproductkeysString1"));
		if(BulkissuingofproductkeysString1.getText().equals(getLocalizedMessage("BulkissuingofproductkeysString1"))) {
			test.log(LogStatus.PASS, "The BulkissuingofproductkeysString1 is match : " + BulkissuingofproductkeysString1.getText());
		} else {
			test.log(LogStatus.FAIL, "The BulkissuingofproductkeysString1 is not match : " + BulkissuingofproductkeysString1.getText());
		}
		logger.info("The Logout String  is : " + BulkissuingofproductkeysString1.getText());		
		softassert.assertAll();
	}
	@Test(priority = 17, groups = { "StringVerification", "UI" })
	public void VerifyImportStringIsDisplayed() throws Exception {
		setTestDesc("Verify that ImportString String is displayed");
		softassert = new SoftAssert();
		UIControl ImportString = homePage.ImportString();		
	    String actual = ImportString.getAttribute("value");   // ✅ FIX HERE
	    String expected = getLocalizedMessage("ImportString");

	    softassert.assertEquals(actual, expected);

	    if(actual.equals(expected)) {
	        test.log(LogStatus.PASS, "The ImportString is match : " + actual);
	    } else {
	        test.log(LogStatus.FAIL, "The ImportString is not match : " + actual);
	    }

	    logger.info("The ImportString String is : " + actual);    

	    softassert.assertAll();
	}
}