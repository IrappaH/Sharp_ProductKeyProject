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
import pages.HomePage;
import pages.LoginPage;
import pages.ProductkeyPage;
import tests.InitialTestSetup;

public class Productkey extends InitialTestSetup {
	HomePage homePage = null;
	ProductkeyPage pkPage = null;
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
		homePage = loginPage.homePage();
		
		
			
	}	


	@Test(priority = 7, groups = { "StringVerification", "UI" })
	public void VerifyViewDeleteIsDisplayed() throws Exception {
		setTestDesc("Verify that ViewDelete String is displayed");
		softassert = new SoftAssert();
		homePage.getProductKeyTab().click();
		pkPage = new ProductkeyPage(getDriver());
		UIControl ViewDeleteString = pkPage.ViewDeleteString();		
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
		UIControl BulkissuingofproductkeysString = pkPage.BulkissuingofproductkeysString();		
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
		UIControl allthefieldsString1 = pkPage.allthefieldsString1();		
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
		UIControl MFPmodelID = pkPage.MFPmodelID();		
		softassert.assertEquals(MFPmodelID.getText(), getLocalizedMessage("MFPmodelIDs"));
		if(MFPmodelID.getText().equals(getLocalizedMessage("MFPmodelIDs"))) {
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
		UIControl MFPserialnumber = pkPage.MFPserialnumber();		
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
		UIControl MFPOptionID = pkPage.MFPOptionID();		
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
		UIControl ApplicationNumber = pkPage.ApplicationNumber();		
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
		   UIControl search = pkPage.search();    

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
		UIControl reset = pkPage.reset();		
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
		pkPage.BulkissuingofproductkeysString().click();
		UIControl BulkissuingofproductkeysString1 = pkPage.BulkissuingofproductkeysString1();		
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
		UIControl ImportString = pkPage.ImportString();		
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