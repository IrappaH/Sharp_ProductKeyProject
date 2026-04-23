package test.script;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import org.testng.ITestContext;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.relevantcodes.extentreports.LogStatus;

import cocoro.lib.uiauto.DriverFactory;
import cocoro.lib.uiauto.UIControl;
import jdk.internal.org.jline.utils.Log;
import pages.HomePage;
import pages.LoginPage;
import pages.ModelAndOptionPage;
import tests.InitialTestSetup;
import util.CSPErrorDetection;

public class ModelAndOptionTest extends InitialTestSetup {
	private HomePage homePage = null;
	private ModelAndOptionPage modeloptionPage = null;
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
		homePage.getModelAndOptionMenu().click();

	}

	@Test(priority = 1, groups = { "StringVerification", "UI" })
	public void verifyModeloptionsStringIsDisplayed() throws Exception {
		setTestDesc("Verify that Modeloptions menu's is string is displayed");
		softassert = new SoftAssert();
		modeloptionPage = new ModelAndOptionPage(getDriver());
		boolean detectCSPError = CSPErrorDetection.detectCSPError(getDriver());
		if (detectCSPError == true) {
			test.log(LogStatus.FAIL, "The CSP is detected... : " + detectCSPError);
		} else {
			test.log(LogStatus.PASS, "No CSP found....: ");
		}
		String usermngString = homePage.getUsermanagementMenu().getText();
		softassert.assertEquals(usermngString, getLocalizedMessage("UsermangString"));

		UIControl ModeloptionsString = modeloptionPage.getModeloptionsString();
		softassert.assertEquals(ModeloptionsString.getText(), getLocalizedMessage("ModeloptionsString"));
		if (ModeloptionsString.getText().equals(getLocalizedMessage("ModeloptionsString"))) {
			test.log(LogStatus.PASS, "The Modeloptions menu's string is match : " + ModeloptionsString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Modeloptions menu's string is not match : " + ModeloptionsString.getText());
		}
		logger.info("The Modeloptions menu's string is : " + ModeloptionsString.getText());
		softassert.assertAll();
	}

	
	@Test(priority = 2, groups = { "StringVerification", "UI" })
	public void verifyModeloptionsfixStringIsDisplayed() throws Exception {
		setTestDesc("Verify that ModeloptionsfixString string is displayed");
		softassert = new SoftAssert();
		modeloptionPage.getModeloptionsfixString().click();
		UIControl ModeloptionsfixString = modeloptionPage.getModeloptionsfixString();
		softassert.assertEquals(ModeloptionsfixString.getText(), getLocalizedMessage("ModeloptionsfixString"));
		if (ModeloptionsfixString.getText().equals(getLocalizedMessage("ModeloptionsfixString"))) {
			test.log(LogStatus.PASS, "The ModeloptionsfixString string is match : " + ModeloptionsfixString.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The ModeloptionsfixString string is not match : " + ModeloptionsfixString.getText());
		}
		logger.info("The ModeloptionsfixString  is : " + ModeloptionsfixString.getText());
		softassert.assertAll();
	}

	@Test(priority = 3, groups = { "StringVerification", "UI" })
	public void verifyMaintainModelStringIsDisplayed() throws Exception {
		setTestDesc("VerifyMaintainModelStringIsDisplayed");
		softassert = new SoftAssert();
		UIControl MaintainModelString = modeloptionPage.getMaintainModelString();
		softassert.assertEquals(MaintainModelString.getText(), getLocalizedMessage("MaintainModelString"));
		if (MaintainModelString.getText().equals(getLocalizedMessage("ModeloptionsString"))) {
			test.log(LogStatus.PASS, "The MaintainModel string is match : " + MaintainModelString.getText());
		} else {
			test.log(LogStatus.FAIL, "The MaintainModel string is not match : " + MaintainModelString.getText());
		}
		logger.info("The MaintainModel string is : " + MaintainModelString.getText());
		softassert.assertAll();
	}

	@Test(priority = 4, groups = { "StringVerification", "UI" })
	public void verifyMaintainoptionStringIsDisplayed() throws Exception {
		setTestDesc("VerifyMaintainoptionStringIsDisplayed");
		softassert = new SoftAssert();
		UIControl MaintainoptionString = modeloptionPage.getMaintainoption();
		softassert.assertEquals(MaintainoptionString.getText(), getLocalizedMessage("Maintaionoption"));
		if (MaintainoptionString.getText().equals(getLocalizedMessage("Maintaionoption"))) {
			test.log(LogStatus.PASS, "The MaintainModel string is match : " + MaintainoptionString.getText());
		} else {
			test.log(LogStatus.FAIL, "The MaintainModel string is not match : " + MaintainoptionString.getText());
		}
		logger.info("The MaintainModel string is : " + MaintainoptionString.getText());
		softassert.assertAll();
	}

	@Test(priority = 5, groups = { "StringVerification", "UI" })
	public void verifyUsageReportStringIsDisplayed() throws Exception {
		setTestDesc("VerifyUsageReportStringIsDisplayed");
		softassert = new SoftAssert();
		UIControl UsageReportString = modeloptionPage.getUsageReport();
		softassert.assertEquals(UsageReportString.getText(), getLocalizedMessage("UsageReport"));
		if (UsageReportString.getText().equals(getLocalizedMessage("UsageReport"))) {
			test.log(LogStatus.PASS, "The UsageReport string is match : " + UsageReportString.getText());
		} else {
			test.log(LogStatus.FAIL, "The UsageReport string is not match : " + UsageReportString.getText());
		}
		logger.info("The UsageReport string is : " + UsageReportString.getText());
		softassert.assertAll();
	}

	@Test(priority = 6, groups = { "StringVerification", "UI" })
	public void verifyReportModelandoptionStringIsDisplayed() throws Exception {
		setTestDesc("VerifyReportModelandoptionStringIsDisplayed");
		softassert = new SoftAssert();
		UIControl ReportModelandoptionString = modeloptionPage.getReportModelandoption();
		softassert.assertEquals(ReportModelandoptionString.getText(), getLocalizedMessage("ReportModelandoption"));
		if (ReportModelandoptionString.getText().equals(getLocalizedMessage("ReportModelandoption"))) {
			test.log(LogStatus.PASS,
					"The ReportModelandoption string is match : " + ReportModelandoptionString.getText());
		} else {
			test.log(LogStatus.FAIL,
					"TheReportModelandoption string is not match : " + ReportModelandoptionString.getText());
		}
		logger.info("The ReportModelandoption string is : " + ReportModelandoptionString.getText());
		softassert.assertAll();
	}

	@Test(priority = 7, groups = { "StringVerification", "UI" })
	public void verifyModelIDisDisplayed() throws Exception {
		setTestDesc("VerifyModelIDisDisplayed");
		softassert = new SoftAssert();
		UIControl ModelID = modeloptionPage.getModelID();
		softassert.assertEquals(ModelID.getText(), getLocalizedMessage("ModelID"));
		if (ModelID.getText().equals(getLocalizedMessage("ModelID"))) {
			test.log(LogStatus.PASS, "The ModelID string is match : " + ModelID.getText());
		} else {
			test.log(LogStatus.FAIL, "ModelID string is not match : " + ModelID.getText());
		}
		logger.info("The ModelID string is : " + ModelID.getText());
		softassert.assertAll();
	}

	@Test(priority = 8, groups = { "StringVerification", "UI" })
	public void verifySeriesnameisDisplayed() throws Exception {
		setTestDesc("VerifySeriesnameisDisplayed");
		softassert = new SoftAssert();
		UIControl Seriesname = modeloptionPage.getSeriesname();
		softassert.assertEquals(Seriesname.getText(), getLocalizedMessage("Seriesname"));
		if (Seriesname.getText().equals(getLocalizedMessage("Seriesname"))) {
			test.log(LogStatus.PASS, "The Seriesname string is match : " + Seriesname.getText());
		} else {
			test.log(LogStatus.FAIL, "Seriesname string is not match : " + Seriesname.getText());
		}
		logger.info("The Seriesname string is : " + Seriesname.getText());
		softassert.assertAll();
	}

	@Test(priority = 9, groups = { "StringVerification", "UI" })
	public void verifyModelnameisDisplayed() throws Exception {
		setTestDesc("VerifyModelnameisDisplayed");
		softassert = new SoftAssert();
		UIControl Modelname = modeloptionPage.getModelname();
		softassert.assertEquals(Modelname.getText(), getLocalizedMessage("Modelname"));
		if (Modelname.getText().equals(getLocalizedMessage("Modelname"))) {
			test.log(LogStatus.PASS, "The Modelname string is match : " + Modelname.getText());
		} else {
			test.log(LogStatus.FAIL, "The Modelname string is not match : " + Modelname.getText());
		}
		logger.info("The Modelname string is : " + Modelname.getText());
		softassert.assertAll();
	}

	@Test(priority = 10, groups = { "StringVerification", "UI" })
	public void verifyOptionlistisDisplayed() throws Exception {
		setTestDesc("VerifyOptionlistisDisplayed");
		softassert = new SoftAssert();
		UIControl Optionlist = modeloptionPage.getOptionlist();
		softassert.assertEquals(Optionlist.getText(), getLocalizedMessage("Optionlist"));
		if (Optionlist.getText().equals(getLocalizedMessage("Optionlist"))) {
			test.log(LogStatus.PASS, "The Optionlist string is match : " + Optionlist.getText());
		} else {
			test.log(LogStatus.FAIL, "The Optionlist string is not match : " + Optionlist.getText());
		}
		logger.info("The Optionlist string is : " + Optionlist.getText());
		softassert.assertAll();
	}

	@Test(priority = 11, groups = { "StringVerification", "UI" })
	public void verifyCreatebuttonIsDisplayed() throws Exception {
		setTestDesc("VerifyCreatebuttonIsDisplayed");
		softassert = new SoftAssert();
		UIControl Createbutton = modeloptionPage.getCreatebutton();
		softassert.assertEquals(Createbutton.getText(), getLocalizedMessage("Createbutton"));
		if (Createbutton.getText().equals(getLocalizedMessage("Createbutton"))) {
			test.log(LogStatus.PASS, "The Createbutton string is match : " + Createbutton.getText());
		} else {
			test.log(LogStatus.FAIL, "The Createbutton string is not match : " + Createbutton.getText());
		}
		logger.info("The Createbutton string is : " + Createbutton.getText());
		softassert.assertAll();
	}

	@Test(priority = 12, groups = { "StringVerification", "UI" })
	public void verifyImportbuttonIsDisplayed() throws Exception {
		setTestDesc("VerifyImportbuttonIsDisplayed");
		softassert = new SoftAssert();
		UIControl Importbutton = modeloptionPage.getImportbutton();
		softassert.assertEquals(Importbutton.getText(), getLocalizedMessage("Importbutton"));
		if (Importbutton.getText().equals(getLocalizedMessage("Importbutton"))) {
			test.log(LogStatus.PASS, "The Importbutton string is match : " + Importbutton.getText());
		} else {
			test.log(LogStatus.FAIL, "The Importbutton string is not match : " + Importbutton.getText());
		}
		logger.info("The Importbutton string is : " + Importbutton.getText());
		softassert.assertAll();
	}

	@Test(priority = 13, groups = { "StringVerification", "UI" })
	public void verifyExportbuttonIsDisplayed() throws Exception {
		setTestDesc("VerifyExportbuttonIsDisplayed");
		softassert = new SoftAssert();
		UIControl Exportbutton = modeloptionPage.getExportbutton();
		softassert.assertEquals(Exportbutton.getText(), getLocalizedMessage("Exportbutton"));
		if (Exportbutton.getText().equals(getLocalizedMessage("Exportbutton"))) {
			test.log(LogStatus.PASS, "The Exportbutton string is match : " + Exportbutton.getText());
		} else {
			test.log(LogStatus.FAIL, "The Exportbutton string is not match : " + Exportbutton.getText());
		}
		logger.info("The Exportbutton string is : " + Exportbutton.getText());
		softassert.assertAll();
	}

	@Test(priority = 14, groups = { "StringVerification", "UI" })
	public void verifyCreatenewMFPInformationStringIsDisplayed() throws Exception {
		setTestDesc("VerifyCreatenewMFPInformationStringIsDisplayed");
		softassert = new SoftAssert();
		modeloptionPage.getCreatebutton().click();
		UIControl CreatenewMFPString = modeloptionPage.getCreatenewMFPString();
		softassert.assertEquals(CreatenewMFPString.getText(), getLocalizedMessage("CreatenewMFPString"));
		if (CreatenewMFPString.getText().equals(getLocalizedMessage("CreatenewMFPString"))) {
			test.log(LogStatus.PASS, "The CreatenewMFPString string is match : " + CreatenewMFPString.getText());
		} else {
			test.log(LogStatus.FAIL, "The CreatenewMFPString string is not match : " + CreatenewMFPString.getText());
		}
		logger.info("The CreatenewMFPString string is : " + CreatenewMFPString.getText());
		softassert.assertAll();
	}

	@Test(priority = 15, groups = { "StringVerification", "UI" })
	public void verifyMFPOptionlistStringIsDisplayed() throws Exception {
		setTestDesc("VerifyMFPOptionlistStringIsDisplayed");
		softassert = new SoftAssert();
		UIControl MFPOptionlist = modeloptionPage.getMFPOptionlist();
		softassert.assertEquals(MFPOptionlist.getText(), getLocalizedMessage("MFPOptionlist"));
		if (MFPOptionlist.getText().equals(getLocalizedMessage("MFPOptionlist"))) {
			test.log(LogStatus.PASS, "The MFPOptionlist string is match : " + MFPOptionlist.getText());
		} else {
			test.log(LogStatus.FAIL, "The MFPOptionlist string is not match : " + MFPOptionlist.getText());
		}
		logger.info("The MFPOptionlist string is : " + MFPOptionlist.getText());
		softassert.assertAll();
	}

	@Test(priority = 16, groups = { "StringVerification", "UI" })
	public void verifyCountryControlflagStringIsDisplayed() throws Exception {
		setTestDesc("VerifyCountryControlflagStringIsDisplayed");
		softassert = new SoftAssert();
		UIControl CountryControlflag = modeloptionPage.getCountryControlflag();
		softassert.assertEquals(CountryControlflag.getText(), getLocalizedMessage("CountryControlflag"));
		if (CountryControlflag.getText().equals(getLocalizedMessage("CountryControlflag"))) {
			test.log(LogStatus.PASS, "The CountryControlflag string is match : " + CountryControlflag.getText());
		} else {
			test.log(LogStatus.FAIL, "The CountryControlflag string is not match : " + CountryControlflag.getText());
		}
		logger.info("The CountryControlflag string is : " + CountryControlflag.getText());
		softassert.assertAll();
	}

	@Test(priority = 17, groups = { "StringVerification", "UI" })
	public void verifyModelIDStringisDisplayed() throws Exception {
		setTestDesc("VerifyModelIDisDisplayed");
		softassert = new SoftAssert();
		UIControl ModelIDString = modeloptionPage.getModelIDString();
		softassert.assertEquals(ModelIDString.getText(), getLocalizedMessage("ModelIDString"));
		if (ModelIDString.getText().equals(getLocalizedMessage("ModelIDString"))) {
			test.log(LogStatus.PASS, "The ModelID string is match : " + ModelIDString.getText());
		} else {
			test.log(LogStatus.FAIL, "ModelID string is not match : " + ModelIDString.getText());
		}
		logger.info("The ModelID string is : " + ModelIDString.getText());
		softassert.assertAll();
	}

	@Test(priority = 18, groups = { "StringVerification", "UI" })
	public void verifySeriesnameStringisDisplayed() throws Exception {
		setTestDesc("VerifySeriesnameisDisplayed");
		softassert = new SoftAssert();
		UIControl SeriesnameString = modeloptionPage.getSeriesnameString();
		softassert.assertEquals(SeriesnameString.getText(), getLocalizedMessage("SeriesnameString"));
		if (SeriesnameString.getText().equals(getLocalizedMessage("SeriesnameString"))) {
			test.log(LogStatus.PASS, "The Seriesname string is match : " + SeriesnameString.getText());
		} else {
			test.log(LogStatus.FAIL, "Seriesname string is not match : " + SeriesnameString.getText());
		}
		logger.info("The Seriesname string is : " + SeriesnameString.getText());
		softassert.assertAll();
	}

	@Test(priority = 19, groups = { "StringVerification", "UI" })
	public void verifyModelnameStringisDisplayed() throws Exception {
		setTestDesc("VerifyModelnameisDisplayed");
		softassert = new SoftAssert();
		UIControl ModelnameString = modeloptionPage.getModelnameString();
		softassert.assertEquals(ModelnameString.getText(), getLocalizedMessage("ModelnameString"));
		if (ModelnameString.getText().equals(getLocalizedMessage("ModelnameString"))) {
			test.log(LogStatus.PASS, "The Modelname string is match : " + ModelnameString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Modelname string is not match : " + ModelnameString.getText());
		}
		logger.info("The Modelname string is : " + ModelnameString.getText());
		softassert.assertAll();
	}

	@Test(priority = 20, groups = { "StringVerification", "UI" })
	public void verifyStatusdropdownisDisplayed() throws Exception {
		setTestDesc("VerifyStatusdropdownisDisplayed");
		softassert = new SoftAssert();
		UIControl Statusdropdown = modeloptionPage.getStatusdropdown();
		softassert.assertEquals(Statusdropdown.getText(), getLocalizedMessage("getStatusdropdown"));
		if (Statusdropdown.getText().equals(getLocalizedMessage("getStatusdropdown"))) {
			test.log(LogStatus.PASS, "The Statusdropdown string is match : " + Statusdropdown.getText());
		} else {
			test.log(LogStatus.FAIL, "The Statusdropdown string is not match : " + Statusdropdown.getText());
		}
		logger.info("The Statusdropdown string is : " + Statusdropdown.getText());
		softassert.assertAll();
	}

	@Test(priority = 21, groups = { "StringVerification", "UI" })
	public void verifyStartdateisDisplayed() throws Exception {
		setTestDesc("VerifyStartdateisDisplayed");
		softassert = new SoftAssert();
		UIControl Startdate = modeloptionPage.getStartdate();
		softassert.assertEquals(Startdate.getText(), getLocalizedMessage("getStartdate"));
		if (Startdate.getText().equals(getLocalizedMessage("getStartdate"))) {
			test.log(LogStatus.PASS, "The Startdate string is match : " + Startdate.getText());
		} else {
			test.log(LogStatus.FAIL, "The Startdate string is not match : " + Startdate.getText());
		}
		logger.info("The Startdate string is : " + Startdate.getText());
		softassert.assertAll();
	}

	@Test(priority = 22, groups = { "StringVerification", "UI" })
	public void verifyEnddateisDisplayed() throws Exception {
		setTestDesc("VerifyEnddateisDisplayed");
		softassert = new SoftAssert();
		UIControl Enddate = modeloptionPage.getEnddate();
		softassert.assertEquals(Enddate.getText(), getLocalizedMessage("getEnddate"));
		if (Enddate.getText().equals(getLocalizedMessage("getEnddate"))) {
			test.log(LogStatus.PASS, "The Enddate string is match : " + Enddate.getText());
		} else {
			test.log(LogStatus.FAIL, "The Enddate string is not match : " + Enddate.getText());
		}
		logger.info("The Startdate string is : " + Enddate.getText());
		softassert.assertAll();
	}

	@Test(priority = 23, groups = { "StringVerification", "UI" })
	public void verifyMFPOptionStringisDisplayed() throws Exception {
		setTestDesc("VerifyMFPOptionStringisDisplayed");
		softassert = new SoftAssert();
		UIControl MFPOptionString = modeloptionPage.getMFPOption();
		softassert.assertEquals(MFPOptionString.getText(), getLocalizedMessage("MFPOption"));
		if (MFPOptionString.getText().equals(getLocalizedMessage("MFPOption"))) {
			test.log(LogStatus.PASS, "The MFPOption String is match : " + MFPOptionString.getText());
		} else {
			test.log(LogStatus.FAIL, "The MFPOption String is not match : " + MFPOptionString.getText());
		}
		logger.info("The MFPOption String is : " + MFPOptionString.getText());
		softassert.assertAll();
	}

	@Test(priority = 24, groups = { "StringVerification", "UI" })
	public void verifyJapancopuntrycheckboxisDisplayed() throws Exception {
		setTestDesc("VerifyJapancopuntrycheckboxisDisplayed");
		softassert = new SoftAssert();
		UIControl JapanString = modeloptionPage.getJapanString();
		softassert.assertEquals(JapanString.getText(), getLocalizedMessage("Japan"));
		if (JapanString.getText().equals(getLocalizedMessage("Japan"))) {
			test.log(LogStatus.PASS, "The Japancopuntry String is match : " + JapanString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Japancopuntry String is not match : " + JapanString.getText());
		}
		logger.info("The Japancopuntry String is : " + JapanString.getText());
		softassert.assertAll();
	}

	@Test(priority = 25, groups = { "StringVerification", "UI" })
	public void verifyAllCountriescheckboxisDisplayed() throws Exception {
		setTestDesc("VerifyAllCountriescheckboxisDisplayed");
		softassert = new SoftAssert();
		UIControl AllCountries = modeloptionPage.getAllCountries();
		softassert.assertEquals(AllCountries.getText(), getLocalizedMessage("AllCountries"));
		if (AllCountries.getText().equals(getLocalizedMessage("AllCountries"))) {
			test.log(LogStatus.PASS, "The AllCountries String is match : " + AllCountries.getText());
		} else {
			test.log(LogStatus.FAIL, "The AllCountries String is not match : " + AllCountries.getText());
		}
		logger.info("The AllCountries String is : " + AllCountries.getText());
		softassert.assertAll();
	}

	@Test(priority = 26, groups = { "StringVerification", "UI" })
	public void verifyCreatenewbuttonisDisplayed() throws Exception {
		setTestDesc("VerifyCreatenewbuttonisDisplayed");
		softassert = new SoftAssert();
		UIControl Createnew = modeloptionPage.getCreatenew();
		softassert.assertEquals(Createnew.getAttribute("value"), getLocalizedMessage("getCreatenew"));
		if (Createnew.getAttribute("value").equals(getLocalizedMessage("getCreatenew"))) {
			test.log(LogStatus.PASS, "The Createnew String is match : " + Createnew.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The Createnew String is not match : " + Createnew.getAttribute("value"));
		}
		logger.info("The Createnew String is : " + Createnew.getAttribute("value"));
		softassert.assertAll();
	}

	@Test(priority = 27, groups = { "StringVerification", "UI" })
	public void verifyCancelbuttonisDisplayed() throws Exception {
		setTestDesc("VerifyCancelbuttonisDisplayed");
		softassert = new SoftAssert();
		UIControl Cancelbutton = modeloptionPage.getCancelbutton();
		softassert.assertEquals(Cancelbutton.getText(), getLocalizedMessage("getCancelbutton"));
		if (Cancelbutton.getText().equals(getLocalizedMessage("getCancelbutton"))) {
			test.log(LogStatus.PASS, "The Cancelbutton String is match : " + Cancelbutton.getText());
		} else {
			test.log(LogStatus.FAIL, "The Cancelbutton String is not match : " + Cancelbutton.getText());
		}
		logger.info("The Cancelbutton String is : " + Cancelbutton.getText());
		softassert.assertAll();
		modeloptionPage.getCancelbutton().click();
	}

	@Test(priority = 28, groups = { "StringVerification", "UI" })
	public void verifyImportanewMFPModelStringisDisplayed() throws Exception {
		setTestDesc("VerifyImportanewMFPModelStringisDisplayed");
		softassert = new SoftAssert();
		modeloptionPage.getImportbutton().click();
		UIControl ImportanewMFPModel = modeloptionPage.getImportanewMFPModel();
		softassert.assertEquals(ImportanewMFPModel.getText(), getLocalizedMessage("ImportanewMFPModel"));
		if (ImportanewMFPModel.getText().equals(getLocalizedMessage("ImportanewMFPModel"))) {
			test.log(LogStatus.PASS, "The ImportanewMFPModel String is match : " + ImportanewMFPModel.getText());
		} else {
			test.log(LogStatus.FAIL, "The ImportanewMFPModel String is not match : " + ImportanewMFPModel.getText());
		}
		logger.info("The ImportanewMFPModel String is : " + ImportanewMFPModel.getText());
		softassert.assertAll();
	}

	@Test(priority = 29, groups = { "StringVerification", "UI" })
	public void verifyPleasespecifyaCSVfileStringisDisplayed() throws Exception {
		setTestDesc("VerifyPleasespecifyaCSVfileStringisDisplayed");
		softassert = new SoftAssert();
		UIControl SpecifyCSVfile = modeloptionPage.getCSVfile();
		softassert.assertEquals(SpecifyCSVfile.getText(), getLocalizedMessage("getCSVfile"));
		if (SpecifyCSVfile.getText().equals(getLocalizedMessage("getCSVfile"))) {
			test.log(LogStatus.PASS, "The PleasespecifyaCSVfile String is match : " + SpecifyCSVfile.getText());
		} else {
			test.log(LogStatus.FAIL, "The PleasespecifyaCSVfile String is not match : " + SpecifyCSVfile.getText());
		}
		logger.info("The PleasespecifyaCSVfile String is : " + SpecifyCSVfile.getText());
		softassert.assertAll();
	}

	@Test(priority = 30, groups = { "StringVerification", "UI" })
	public void verifyCSVfileStringisDisplayed() throws Exception {
		setTestDesc("VerifyCSVfileStringisDisplayed");
		softassert = new SoftAssert();
		UIControl CSVfile = modeloptionPage.getCSVfile1();
		softassert.assertEquals(CSVfile.getText(), getLocalizedMessage("CSVfile"));
		if (CSVfile.getText().equals(getLocalizedMessage("CSVfile"))) {
			test.log(LogStatus.PASS, "The CSVfile String is match : " + CSVfile.getText());
		} else {
			test.log(LogStatus.FAIL, "The CSVfileString is not match : " + CSVfile.getText());
		}
		logger.info("The CSVfile String is : " + CSVfile.getText());
		softassert.assertAll();
	}

	@Test(priority = 31, groups = { "StringVerification", "UI" })
	public void verifyImportbuttonisDisplayed() throws Exception {
		setTestDesc("VerifyImportbuttonisDisplayed");
		softassert = new SoftAssert();
		UIControl Import = modeloptionPage.getImport();
		softassert.assertEquals(Import.getAttribute("value"), getLocalizedMessage("Import"));
		if (Import.getAttribute("value").equals(getLocalizedMessage("Import"))) {
			test.log(LogStatus.PASS, "The Importbutton String is match : " + Import.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The Importbutton String is not match : " + Import.getAttribute("value"));
		}
		logger.info("The Importbutton String is : " + Import.getAttribute("value"));
		softassert.assertAll();
	}

	@Test(priority = 32, groups = { "StringVerification", "UI" })
	public void verifyCancelbuttontringisDisplayed() throws Exception {
		setTestDesc("VerifyCancelbuttontringisDisplayed");
		softassert = new SoftAssert();
		UIControl Cancel = modeloptionPage.getCancel();
		softassert.assertEquals(Cancel.getText(), getLocalizedMessage("Cancel"));
		if (Cancel.getText().equals(getLocalizedMessage("Cancel"))) {
			test.log(LogStatus.PASS, "The Cancelbutton String is match : " + Cancel.getText());
		} else {
			test.log(LogStatus.FAIL, "The Cancelbutton String is not match : " + Cancel.getText());
		}
		logger.info("The Cancelbutton String is : " + Cancel.getText());
		softassert.assertAll();
		modeloptionPage.getCancel().click();
	}

	@Test(priority = 33, groups = { "StringVerification", "UI" })
	public void verifyExportMFPModelinformationStringisDisplayed() throws Exception {
		setTestDesc("VerifyExportMFPModelinformationStringisDisplayed");
		softassert = new SoftAssert();
		modeloptionPage.getExportbutton().click();
		UIControl ExportMFPInformation = modeloptionPage.getExportMFPInformation();
		softassert.assertEquals(ExportMFPInformation.getText(), getLocalizedMessage("ExportMFPInformation"));
		if (ExportMFPInformation.getText().equals(getLocalizedMessage("ExportMFPInformation"))) {
			test.log(LogStatus.PASS, "The ExportMFPInformation String is match : " + ExportMFPInformation.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The ExportMFPInformation String is not match : " + ExportMFPInformation.getText());
		}
		logger.info("The ExportMFPInformation String is : " + ExportMFPInformation.getText());
		modeloptionPage.Clickcancelbtn().click();
		softassert.assertAll();
	}

	@Test(priority = 34, groups = { "StringVerification", "UI" })
	public void verifythefilewillbeexportewiththefollowingnameStringisDisplayed() throws Exception {
		setTestDesc("VerifythefilewillbeexportewiththefollowingnameStringisDisplayed");
		softassert = new SoftAssert();

		modeloptionPage.getExportbutton().click();
		UIControl Exportfilename = modeloptionPage.getExportfilename();
		softassert.assertEquals(Exportfilename.getText(), getLocalizedMessage("Exportfilename"));
		if (Exportfilename.getText().equals(getLocalizedMessage("Exportfilename"))) {
			test.log(LogStatus.PASS, "The Exportfilename String is match : " + Exportfilename.getText());
		} else {
			test.log(LogStatus.FAIL, "The Exportfilename String is not match : " + Exportfilename.getText());
		}
		logger.info("The Exportfilename String is : " + Exportfilename.getText());
		modeloptionPage.Clickcancelbtn().click();
		softassert.assertAll();
	}

	@Test(priority = 35, groups = { "StringVerification", "UI" }, enabled = false)
	public void verifyCSVfile1StringisDisplayed() throws Exception {
		setTestDesc("Verify CSV file String is Displayed");
		softassert = new SoftAssert();
		modeloptionPage.getExportbutton().click();
		UIControl CSV = modeloptionPage.getCSV();
		String currentTime = "* CSVファイル： ModelInfo" + LocalDateTime.now(ZoneId.of("Asia/Kolkata")).plusMinutes(21)				
		.format(DateTimeFormatter.ofPattern("yyyyMMddhhmm a")).substring(0, 11);	
		
		softAssert.assertTrue(CSV.getText().contains(currentTime + " .csv"));
		logger.info("The CSVfile String is : " + CSV.getText());
		if (CSV.getText().equals(getLocalizedMessage("getCSV"))) {
			test.log(LogStatus.PASS, "The CSVfile String is match : " + CSV.getText());
		} else {
			test.log(LogStatus.FAIL, "The CSVfile String is not match : " + CSV.getText());
		}
		logger.info("The CSVfile String is : " + CSV.getText());
		modeloptionPage.Clickcancelbtn().click();
		softassert.assertAll();
	}

	@Test(priority = 36, groups = { "StringVerification", "UI" })
	public void verifyexportbuttonStringisDisplayed() throws Exception {
		setTestDesc("VerifyexportbuttonStringisDisplayed");
		softassert = new SoftAssert();
		UIControl ExportbuttonString = modeloptionPage.getExportbuttonString();
		softassert.assertEquals(ExportbuttonString.getAttribute("value"), getLocalizedMessage("ExportbuttonString"));
		if (ExportbuttonString.getAttribute("value").equals(getLocalizedMessage("ExportbuttonString"))) {
			test.log(LogStatus.PASS, "The Exportbutton String is match : " + ExportbuttonString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL,
					"The Exportbutton String is not match : " + ExportbuttonString.getAttribute("value"));
		}
		logger.info("The Exportbutton String is : " + ExportbuttonString.getAttribute("value"));
		softassert.assertAll();
	}

	@Test(priority = 37, groups = { "StringVerification", "UI" })
	public void verifyCancelbuttonStringisDisplayed() throws Exception {
		setTestDesc("VerifyCancelbuttonStringisDisplayed");
		softassert = new SoftAssert();

		modeloptionPage.getExportbutton().click();
		UIControl CancelbuttonString = modeloptionPage.getCancelbuttonString();
		softassert.assertEquals(CancelbuttonString.getAttribute("value"), getLocalizedMessage("CancelbuttonString"));
		if (CancelbuttonString.getAttribute("value").equals(getLocalizedMessage("CancelbuttonString"))) {
			test.log(LogStatus.PASS, "The Cancelbutton String is match : " + CancelbuttonString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL,
					"The Cancelbutton String is not match : " + CancelbuttonString.getAttribute("value"));
		}
		logger.info("The Exportbutton String is : " + CancelbuttonString.getAttribute("value"));
		modeloptionPage.Clickcancelbtn().click();
		softassert.assertAll();
		//modeloptionPage.getCancelbuttonString().click();
	}

	@Test(priority = 38, groups = { "StringVerification", "UI" })
	public void verifyMFPModeldetailStringisdisplayed() throws Exception {
		setTestDesc("VerifyMFPModeldetailStringisdisplayed");
		softassert = new SoftAssert();
		modeloptionPage.getMFPModel().click();
		UIControl MFPModeldetail = modeloptionPage.getMFPModeldetail();
		softassert.assertEquals(MFPModeldetail.getText(), getLocalizedMessage("MFPModeldetail"));
		if (MFPModeldetail.getText().equals(getLocalizedMessage("MFPModeldetail"))) {
			test.log(LogStatus.PASS, "The MFPModeldetail String is match : " + MFPModeldetail.getText());
		} else {
			test.log(LogStatus.FAIL, "The MFPModeldetail String is not match : " + MFPModeldetail.getText());
		}
		logger.info("The MFPModeldetail String is : " + MFPModeldetail.getText());
		softassert.assertAll();
	}

	@Test(priority = 39, groups = { "StringVerification", "UI" })
	public void verifyMFPModelIDStringisdisplayed() throws Exception {
		setTestDesc("VerifyMFPModelIDStringisdisplayed");
		softassert = new SoftAssert();
		UIControl MFPModelID = modeloptionPage.getMFPModelID();
		softassert.assertEquals(MFPModelID.getText(), getLocalizedMessage("MFPModelID"));
		if (MFPModelID.getText().equals(getLocalizedMessage("MFPModelID"))) {
			test.log(LogStatus.PASS, "The MFPModelID String is match : " + MFPModelID.getText());
		} else {
			test.log(LogStatus.FAIL, "The MFPModelID String is not match : " + MFPModelID.getText());
		}
		logger.info("The MFPModelID String is : " + MFPModelID.getText());
		softassert.assertAll();
	}

	@Test(priority = 40, groups = { "StringVerification", "UI" })
	public void verifydetailsStringisdisplayed() throws Exception {
		setTestDesc("VerifydetailsStringisdisplayeds");
		softassert = new SoftAssert();
		UIControl detailsString = modeloptionPage.getdetailsString();
		softassert.assertEquals(detailsString.getText(), getLocalizedMessage("detailsString"));
		if (detailsString.getText().equals(getLocalizedMessage("detailsString"))) {
			test.log(LogStatus.PASS, "The details String is match : " + detailsString.getText());
		} else {
			test.log(LogStatus.FAIL, "The details String is not match : " + detailsString.getText());
		}
		logger.info("The details  String is : " + detailsString.getText());
		softassert.assertAll();
	}

	@Test(priority = 41, groups = { "StringVerification", "UI" })
	public void verifyMFPModelnameStringisdisplayed() throws Exception {
		setTestDesc("VerifyMFPModelnameStringisdisplayed");
		softassert = new SoftAssert();
		UIControl MFPModelname = modeloptionPage.getMFPModelname();
		softassert.assertEquals(MFPModelname.getText(), getLocalizedMessage("MFPModelname"));
		if (MFPModelname.getText().equals(getLocalizedMessage("MFPModelname"))) {
			test.log(LogStatus.PASS, "The MFPModelname String is match : " + MFPModelname.getText());
		} else {
			test.log(LogStatus.FAIL, "The MFPModelname String is not match : " + MFPModelname.getText());
		}
		logger.info("The MFPModelname String is : " + MFPModelname.getText());
		softassert.assertAll();
	}

	@Test(priority = 42, groups = { "StringVerification", "UI" })
	public void verifyStatusStringisdisplayed() throws Exception {
		setTestDesc("VerifyStatusStringisdisplayed");
		softassert = new SoftAssert();
		UIControl StatusString = modeloptionPage.getStatusString();
		softassert.assertEquals(StatusString.getText(), getLocalizedMessage("StatusString"));
		if (StatusString.getText().equals(getLocalizedMessage("StatusString"))) {
			test.log(LogStatus.PASS, "The Status String is match : " + StatusString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Status String is not match : " + StatusString.getText());
		}
		logger.info("The Status String is : " + StatusString.getText());
		softassert.assertAll();
	}

	@Test(priority = 43, groups = { "StringVerification", "UI" })
	public void verifyStartdateStringisdisplayed() throws Exception {
		setTestDesc("VerifyStartdateStringisdisplayed");
		softassert = new SoftAssert();
		UIControl StartdateString = modeloptionPage.getStartdateString();
		softassert.assertEquals(StartdateString.getText(), getLocalizedMessage("StartdateString"));
		if (StartdateString.getText().equals(getLocalizedMessage("StartdateString"))) {
			test.log(LogStatus.PASS, "The Startdate String is match : " + StartdateString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Startdate String is not match : " + StartdateString.getText());
		}
		logger.info("The Startdate String is : " + StartdateString.getText());
		softassert.assertAll();
	}

	@Test(priority = 44, groups = { "StringVerification", "UI" })
	public void verifyEnddateStringisdisplayed() throws Exception {
		setTestDesc("VerifyEnddateStringisdisplayed");
		softassert = new SoftAssert();
		UIControl EnddateString = modeloptionPage.getEnddateString();
		softassert.assertEquals(EnddateString.getText(), getLocalizedMessage("EnddateString"));
		if (EnddateString.getText().equals(getLocalizedMessage("EnddateString"))) {
			test.log(LogStatus.PASS, "The Enddate String is match : " + EnddateString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Enddate String is not match : " + EnddateString.getText());
		}
		logger.info("The Enddate String is : " + EnddateString.getText());
		softassert.assertAll();
	}

	@Test(priority = 45, groups = { "StringVerification", "UI" })
	public void verifyMFPOptionlistStringisdisplayed() throws Exception {
		setTestDesc("VerifyMFPOptionlistStringisdisplayed");
		softassert = new SoftAssert();
		UIControl MFPOptionlistString = modeloptionPage.getMFPOptionlistString();
		softassert.assertEquals(MFPOptionlistString.getText(), getLocalizedMessage("MFPOptionlistString"));
		if (MFPOptionlistString.getText().equals(getLocalizedMessage("MFPOptionlistString"))) {
			test.log(LogStatus.PASS, "The MFPOptionlist String is match : " + MFPOptionlistString.getText());
		} else {
			test.log(LogStatus.FAIL, "The MFPOptionlist String is not match : " + MFPOptionlistString.getText());
		}
		logger.info("The MFPOptionlist String is : " + MFPOptionlistString.getText());
		softassert.assertAll();
	}

	@Test(priority = 46, groups = { "StringVerification", "UI" })
	public void verifyMFPOptionStringisdisplayed() throws Exception {
		setTestDesc("VerifyMFPOptionStringisdisplayeds");
		softassert = new SoftAssert();
		UIControl MFPOptionString = modeloptionPage.getMFPOptionString();
		softassert.assertEquals(MFPOptionString.getText(), getLocalizedMessage("MFPOptionString"));
		if (MFPOptionString.getText().equals(getLocalizedMessage("MFPOptionString"))) {
			test.log(LogStatus.PASS, "The MFPOption String is match : " + MFPOptionString.getText());
		} else {
			test.log(LogStatus.FAIL, "The MFPOption String is not match : " + MFPOptionString.getText());
		}
		logger.info("The MFPOption String is : " + MFPOptionString.getText());
		softassert.assertAll();
	}

	@Test(priority = 47, groups = { "StringVerification", "UI" })
	public void verifyCountryControlflagStringisdisplayed() throws Exception {
		setTestDesc("VerifyCountryControlflagStringisdisplayed");
		softassert = new SoftAssert();
		UIControl CountryControlflagString = modeloptionPage.getCountryControlflagString();
		softassert.assertEquals(CountryControlflagString.getText(), getLocalizedMessage("CountryControlflagString"));
		if (CountryControlflagString.getText().equals(getLocalizedMessage("CountryControlflagString"))) {
			test.log(LogStatus.PASS, "The CountryControlflag String is match : " + CountryControlflagString.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The CountryControlflag String is not match : " + CountryControlflagString.getText());
		}
		logger.info("The CountryControlflag String is : " + CountryControlflagString.getText());
		softassert.assertAll();
	}

	@Test(priority = 48, groups = { "StringVerification", "UI" })
	public void verifyJapanStringisdisplayed() throws Exception {
		setTestDesc("VerifyJapanStringisdisplayed");
		softassert = new SoftAssert();
		UIControl JapanString = modeloptionPage.getJapanCountryString();
		softassert.assertEquals(JapanString.getText(), getLocalizedMessage("JapanString"));
		if (JapanString.getText().equals(getLocalizedMessage("JapanString"))) {
			test.log(LogStatus.PASS, "The Japan String is match : " + JapanString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Japan String is not match : " + JapanString.getText());
		}
		logger.info("The Japan Stringis : " + JapanString.getText());
		softassert.assertAll();
	}

	@Test(priority = 49, groups = { "StringVerification", "UI" })
	public void verifyAllCountriesStringisdisplayed() throws Exception {
		setTestDesc("VerifyAllCountriesStringisdisplayed");
		softassert = new SoftAssert();
		UIControl AllCountriesString = modeloptionPage.getAllCountriesString();
		softassert.assertEquals(AllCountriesString.getText(), getLocalizedMessage("AllCountriesString"));
		if (AllCountriesString.getText().equals(getLocalizedMessage("AllCountriesString"))) {
			test.log(LogStatus.PASS, "The AllCountries String is match : " + AllCountriesString.getText());
		} else {
			test.log(LogStatus.FAIL, "The AllCountries String is not match : " + AllCountriesString.getText());
		}
		logger.info("The AllCountries String is : " + AllCountriesString.getText());
		softassert.assertAll();
	}

	@Test(priority = 50, groups = { "StringVerification", "UI" })
	public void verifyChangebuttonStringisdisplayed() throws Exception {
		setTestDesc("VerifyChangebuttonStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Changebutton = modeloptionPage.getChangebutton();
		softassert.assertEquals(Changebutton.getText(), getLocalizedMessage("Changebutton"));
		if (Changebutton.getText().equals(getLocalizedMessage("Changebutton"))) {
			test.log(LogStatus.PASS, "The Changebutton String is match : " + Changebutton.getText());
		} else {
			test.log(LogStatus.FAIL, "The Changebutton String is not match : " + Changebutton.getText());
		}
		logger.info("The Changebutton String is : " + Changebutton.getText());
		softassert.assertAll();
	}

	@Test(priority = 51, groups = { "StringVerification", "UI" })
	public void verifyDeletebuttonStringisdisplayed() throws Exception {
		setTestDesc("VerifyDeletebuttonStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Deletebutton = modeloptionPage.getDeletebutton();
		softassert.assertEquals(Deletebutton.getText(), getLocalizedMessage("Deletebutton"));
		if (Deletebutton.getText().equals(getLocalizedMessage("Deletebutton"))) {
			test.log(LogStatus.PASS, "The Deletebutton String is match : " + Deletebutton.getText());
		} else {
			test.log(LogStatus.FAIL, "The Deletebutton String is not match : " + Deletebutton.getText());
		}
		logger.info("The Deletebutton String is : " + Deletebutton.getText());
		softassert.assertAll();
	}

	@Test(priority = 52, groups = { "StringVerification", "UI" })
	public void verifyClosebuttonStringisdisplayed() throws Exception {
		setTestDesc("VerifyClosebuttonStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Closebutton = modeloptionPage.getClosebutton();
		softassert.assertEquals(Closebutton.getText(), getLocalizedMessage("Closebutton"));
		if (Closebutton.getText().equals(getLocalizedMessage("Closebutton"))) {
			test.log(LogStatus.PASS, "The Closebutton String is match : " + Closebutton.getText());
		} else {
			test.log(LogStatus.FAIL, "The Closebutton String is not match : " + Closebutton.getText());
		}
		logger.info("The Closebutton String is : " + Closebutton.getText());
		softassert.assertAll();
	}

	@Test(priority = 53, groups = { "StringVerification", "UI" })
	public void verifyDeleteMFPinformationStringisdisplayed() throws Exception {
		setTestDesc("VerifyDeleteMFPinformationStringisdisplayed");
		softassert = new SoftAssert();
		modeloptionPage.getDeletebutton().click();
		UIControl DeleteMFPinformation = modeloptionPage.getDeleteMFPinformation();
		softassert.assertEquals(DeleteMFPinformation.getText(), getLocalizedMessage("DeleteMFPinformation"));
		if (DeleteMFPinformation.getText().equals(getLocalizedMessage("DeleteMFPinformation"))) {
			test.log(LogStatus.PASS, "The DeleteMFPinformation String is match : " + DeleteMFPinformation.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The DeleteMFPinformation String is not match : " + DeleteMFPinformation.getText());
		}
		logger.info("The DeleteMFPinformation String is : " + DeleteMFPinformation.getText());
		softassert.assertAll();
	}

	@Test(priority = 54, groups = { "StringVerification", "UI" })
	public void verifyYesbuttonStringisdisplayed() throws Exception {
		setTestDesc("VerifyYesbuttonStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Yesbutton = modeloptionPage.getYesbutton();
		softassert.assertEquals(Yesbutton.getAttribute("value"), getLocalizedMessage("Yesbutton"));
		if (Yesbutton.getAttribute("value").equals(getLocalizedMessage("Yesbutton"))) {
			test.log(LogStatus.PASS, "The YesbuttonString is match : " + Yesbutton.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The Yesbutton String is not match : " + Yesbutton.getAttribute("value"));
		}
		logger.info("The Yesbutton String is : " + Yesbutton.getAttribute("value"));
		softassert.assertAll();
	}

	@Test(priority = 55, groups = { "StringVerification", "UI" })
	public void verifyNobuttonStringisdisplayed() throws Exception {
		setTestDesc("VerifyNobuttonStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Nobutton = modeloptionPage.getNobutton();
		softassert.assertEquals(Nobutton.getAttribute("value"), getLocalizedMessage("Nobutton"));
		if (Nobutton.getAttribute("value").equals(getLocalizedMessage("Nobutton"))) {
			test.log(LogStatus.PASS, "The Nobutton String is match : " + Nobutton.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The Nobutton String is not match : " + Nobutton.getAttribute("value"));
		}
		logger.info("The Nobutton String is : " + Nobutton.getAttribute("value"));
		softassert.assertAll();
		modeloptionPage.getNobutton().click();
	}

	@Test(priority = 56, groups = { "StringVerification", "UI" })
	public void verifyChangeMFPinformationStringisdisplayed() throws Exception {
		setTestDesc("VerifyChangeMFPinformationStringisdisplayed");
		softassert = new SoftAssert();
		modeloptionPage.getChangebutton().click();
		UIControl ChangeMFPinformation = modeloptionPage.getChangeMFPinformation();
		softassert.assertEquals(ChangeMFPinformation.getText(), getLocalizedMessage("ChangeMFPinformation"));
		if (ChangeMFPinformation.getText().equals(getLocalizedMessage("ChangeMFPinformation"))) {
			test.log(LogStatus.PASS, "The ChangeMFPinformation String is match : " + ChangeMFPinformation.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The ChangeMFPinformation String is not match : " + ChangeMFPinformation.getText());
		}
		logger.info("The ChangeMFPinformation String is : " + ChangeMFPinformation.getText());
		softassert.assertAll();
	}

	@Test(priority = 57, groups = { "StringVerification", "UI" })
	public void verifyModelIDString1isdisplayed() throws Exception {
		setTestDesc("VerifyModelIDString1isdisplayed");
		softassert = new SoftAssert();
		UIControl ModelIDString1 = modeloptionPage.getModelIDString1();
		softassert.assertEquals(ModelIDString1.getText(), getLocalizedMessage("ModelIDString1"));
		if (ModelIDString1.getText().equals(getLocalizedMessage("ModelIDString1"))) {
			test.log(LogStatus.PASS, "The ModelIDString1 String is match : " + ModelIDString1.getText());
		} else {
			test.log(LogStatus.FAIL, "The ModelIDString1 String is not match : " + ModelIDString1.getText());
		}
		logger.info("The ModelIDString1 String is : " + ModelIDString1.getText());
		softassert.assertAll();
	}

	@Test(priority = 58, groups = { "StringVerification", "UI" })
	public void verifydetailsString1isdisplayed() throws Exception {
		setTestDesc("VerifydetailsString1isdisplayed");
		softassert = new SoftAssert();
		UIControl detailsString1 = modeloptionPage.getdetailsString1();
		softassert.assertEquals(detailsString1.getText(), getLocalizedMessage("detailsString1"));
		if (detailsString1.getText().equals(getLocalizedMessage("detailsString1"))) {
			test.log(LogStatus.PASS, "The detailsString1 is match : " + detailsString1.getText());
		} else {
			test.log(LogStatus.FAIL, "The detailsString1  is not match : " + detailsString1.getText());
		}
		logger.info("The detailsString1 is : " + detailsString1.getText());
		softassert.assertAll();
	}

	@Test(priority = 59, groups = { "StringVerification", "UI" })
	public void verifyModelnameisdisplayed() throws Exception {
		setTestDesc("VerifyModelnameisdisplayed");
		softassert = new SoftAssert();
		UIControl Modelname = modeloptionPage.getModelname1String();
		softassert.assertEquals(Modelname.getText(), getLocalizedMessage("Modelname1"));
		if (Modelname.getText().equals(getLocalizedMessage("Modelname1"))) {
			test.log(LogStatus.PASS, "The Modelname is match : " + Modelname.getText());
		} else {
			test.log(LogStatus.FAIL, "The Modelname  is not match : " + Modelname.getText());
		}
		logger.info("The Modelname is : " + Modelname.getText());
		softassert.assertAll();
	}

	@Test(priority = 60, groups = { "StringVerification", "UI" })
	public void verifyStatusisdisplayed() throws Exception {
		setTestDesc("VerifyStatusisdisplayed");
		softassert = new SoftAssert();
		UIControl Status = modeloptionPage.getStatus();
		softassert.assertEquals(Status.getText(), getLocalizedMessage("Status"));
		if (Status.getText().equals(getLocalizedMessage("Status"))) {
			test.log(LogStatus.PASS, "The Status is match : " + Status.getText());
		} else {
			test.log(LogStatus.FAIL, "The Status  is not match : " + Status.getText());
		}
		logger.info("The Statusis : " + Status.getText());
		softassert.assertAll();
	}

	@Test(priority = 61, groups = { "StringVerification", "UI" })
	public void verifyStartdateisdisplayed() throws Exception {
		setTestDesc("VerifyStartdateisdisplayed");
		softassert = new SoftAssert();
		UIControl Startdate = modeloptionPage.getStartdate1();
		softassert.assertEquals(Startdate.getText(), getLocalizedMessage("Startdate1"));
		if (Startdate.getText().equals(getLocalizedMessage("Startdate1"))) {
			test.log(LogStatus.PASS, "The Startdate is match : " + Startdate.getText());
		} else {
			test.log(LogStatus.FAIL, "The Startdate  is not match : " + Startdate.getText());
		}
		logger.info("The Startdate is : " + Startdate.getText());
		softassert.assertAll();
	}

	@Test(priority = 62, groups = { "StringVerification", "UI" })
	public void verifyEnddateisdisplayed() throws Exception {
		setTestDesc("VerifyEnddateisdisplayed");
		softassert = new SoftAssert();
		UIControl Enddate = modeloptionPage.getEnddate1();
		softassert.assertEquals(Enddate.getText(), getLocalizedMessage("Enddate1"));
		if (Enddate.getText().equals(getLocalizedMessage("Enddate1"))) {
			test.log(LogStatus.PASS, "The Enddate is match : " + Enddate.getText());
		} else {
			test.log(LogStatus.FAIL, "The Enddate  is not match : " + Enddate.getText());
		}
		logger.info("The Enddate is : " + Enddate.getText());
		softassert.assertAll();
	}

	@Test(priority = 63, groups = { "StringVerification", "UI" })
	public void verifyMFPlistStringisdisplayed() throws Exception {
		setTestDesc("VerifyMFPlistStringisdisplayed");
		softassert = new SoftAssert();
		UIControl MFPlist = modeloptionPage.getMFPlist();
		softassert.assertEquals(MFPlist.getText(), getLocalizedMessage("MFPlist"));
		if (MFPlist.getText().equals(getLocalizedMessage("MFPlist"))) {
			test.log(LogStatus.PASS, "The MFPlist is match : " + MFPlist.getText());
		} else {
			test.log(LogStatus.FAIL, "The MFPlist  is not match : " + MFPlist.getText());
		}
		logger.info("The MFPlist is : " + MFPlist.getText());
		softassert.assertAll();
	}

	@Test(priority = 64, groups = { "StringVerification", "UI" })
	public void verifyAvailableStringisdisplayed() throws Exception {
		setTestDesc("VerifyAvailableStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Available = modeloptionPage.getAvailable();
		softassert.assertEquals(Available.getText(), getLocalizedMessage("Available"));
		if (Available.getText().equals(getLocalizedMessage("Available"))) {
			test.log(LogStatus.PASS, "The Available is match : " + Available.getText());
		} else {
			test.log(LogStatus.FAIL, "The Available  is not match : " + Available.getText());
		}
		logger.info("The Available is : " + Available.getText());
		softassert.assertAll();
	}

	@Test(priority = 65, groups = { "StringVerification", "UI" })
	public void verifyMFPOption1Stringisdisplayed() throws Exception {
		setTestDesc("VerifyMFPOption1Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl MFPOption1 = modeloptionPage.getMFPOption1();
		softassert.assertEquals(MFPOption1.getText(), getLocalizedMessage("MFPOption1"));
		if (MFPOption1.getText().equals(getLocalizedMessage("MFPOption1"))) {
			test.log(LogStatus.PASS, "The MFPOption1 is match : " + MFPOption1.getText());
		} else {
			test.log(LogStatus.FAIL, "The MFPOption1  is not match : " + MFPOption1.getText());
		}
		logger.info("The MFPOption1 is : " + MFPOption1.getText());
		softassert.assertAll();
	}

	@Test(priority = 66, groups = { "StringVerification", "UI" })
	public void verifyControlflagStringisdisplayed() throws Exception {
		setTestDesc("VerifyControlflagStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Controlflag = modeloptionPage.getControlflag();
		softassert.assertEquals(Controlflag.getText(), getLocalizedMessage("Controlflag"));
		if (Controlflag.getText().equals(getLocalizedMessage("Controlflag"))) {
			test.log(LogStatus.PASS, "The Controlflag is match : " + Controlflag.getText());
		} else {
			test.log(LogStatus.FAIL, "The Controlflag  is not match : " + Controlflag.getText());
		}
		logger.info("The Controlflag is : " + Controlflag.getText());
		softassert.assertAll();
	}

	@Test(priority = 67, groups = { "StringVerification", "UI" })
	public void verifyJapanCountryStringisdisplayed() throws Exception {
		setTestDesc("VerifyJapanCountryStringisdisplayed");
		softassert = new SoftAssert();
		UIControl JapanCountry = modeloptionPage.getJapanCountry();
		softassert.assertEquals(JapanCountry.getText(), getLocalizedMessage("JapanCountry"));
		if (JapanCountry.getText().equals(getLocalizedMessage("JapanCountry"))) {
			test.log(LogStatus.PASS, "The JapanCountry is match : " + JapanCountry.getText());
		} else {
			test.log(LogStatus.FAIL, "The JapanCountry  is not match : " + JapanCountry.getText());
		}
		logger.info("The JapanCountry is : " + JapanCountry.getText());
		softassert.assertAll();
	}

	@Test(priority = 68, groups = { "StringVerification", "UI" })
	public void verifyAllCountryStringisdisplayed() throws Exception {
		setTestDesc("VerifyAllCountryStringisdisplayed");
		softassert = new SoftAssert();
		UIControl AllCountry = modeloptionPage.getAllCountry();
		softassert.assertEquals(AllCountry.getText(), getLocalizedMessage("AllCountry"));
		if (AllCountry.getText().equals(getLocalizedMessage("AllCountry"))) {
			test.log(LogStatus.PASS, "The AllCountry is match : " + AllCountry.getText());
		} else {
			test.log(LogStatus.FAIL, "The AllCountry  is not match : " + AllCountry.getText());
		}
		logger.info("The AllCountry is : " + AllCountry.getText());
		softassert.assertAll();
	}

	@Test(priority = 69, groups = { "StringVerification", "UI" })
	public void verifyUpdatebuttonisdisplayed() throws Exception {
		setTestDesc("VerifyUpdatebuttonisdisplayed");
		softassert = new SoftAssert();
		UIControl Updatebutton = modeloptionPage.getUpdatebutton();
		softassert.assertEquals(Updatebutton.getAttribute("value"), getLocalizedMessage("Updatebutton"));
		if (Updatebutton.getAttribute("value").equals(getLocalizedMessage("Updatebutton"))) {
			test.log(LogStatus.PASS, "The Updatebutton is match : " + Updatebutton.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The Updatebutton is not match : " + Updatebutton.getAttribute("value"));
		}
		logger.info("The Updatebutton is : " + Updatebutton.getAttribute("value"));
		softassert.assertAll();
	}

	@Test(priority = 70, groups = { "StringVerification", "UI" })
	public void verifyCancelbuttonStringisdisplayed() throws Exception {
		setTestDesc("VerifyCancelbuttonStringisdisplayed");
		softassert = new SoftAssert();
		UIControl CancelbuttonString = modeloptionPage.getCancelbuttonString1();
		softassert.assertEquals(CancelbuttonString.getAttribute("value"), getLocalizedMessage("CancelbuttonString1"));
		if (CancelbuttonString.getAttribute("value").equals(getLocalizedMessage("CancelbuttonString1"))) {
			test.log(LogStatus.PASS, "The CancelbuttonString is match : " + CancelbuttonString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL,
					"The CancelbuttonString is not match : " + CancelbuttonString.getAttribute("value"));
		}
		logger.info("The CancelbuttonString is : " + CancelbuttonString.getAttribute("value"));
		softassert.assertAll();
		modeloptionPage.getCancelbuttonString1().click();
		Thread.sleep(1000);
		modeloptionPage.getClosebutton().click();
	}

	@Test(priority = 71, groups = { "StringVerification", "UI" })
	public void verifyOptionIDStringisdisplayed() throws Exception {
		setTestDesc("VerifyOptionIDStringisdisplayed");
		softassert = new SoftAssert();
		modeloptionPage.getMaintainoption().click();
		UIControl OptionID = modeloptionPage.getOptionID();
		softassert.assertEquals(OptionID.getText(), getLocalizedMessage("OptionID"));
		if (OptionID.getText().equals(getLocalizedMessage("OptionID"))) {
			test.log(LogStatus.PASS, "The OptionID String is match : " + OptionID.getText());
		} else {
			test.log(LogStatus.FAIL, "The OptionID String is not match : " + OptionID.getText());
		}
		logger.info("The OptionID String is : " + OptionID.getText());
		softassert.assertAll();
	}

	@Test(priority = 72, groups = { "StringVerification", "UI" })
	public void verifyPrefixStringisdisplayed() throws Exception {
		setTestDesc("VerifyPrefixStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Prefix = modeloptionPage.getPrefix();
		softassert.assertEquals(Prefix.getText(), getLocalizedMessage("Prefix"));
		if (Prefix.getText().equals(getLocalizedMessage("Prefix"))) {
			test.log(LogStatus.PASS, "The Prefix String is match : " + Prefix.getText());
		} else {
			test.log(LogStatus.FAIL, "The Prefix String is not match : " + Prefix.getText());
		}
		logger.info("The Prefix String is : " + Prefix.getText());
		softassert.assertAll();
	}

	@Test(priority = 73, groups = { "StringVerification", "UI" })
	public void verifyPrimenumberforcheckStringisdisplayed() throws Exception {
		setTestDesc("VerifyPrimenumberforcheckStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Primenumberforcheck = modeloptionPage.getPrimenumberforcheck();
		softassert.assertEquals(Primenumberforcheck.getText(), getLocalizedMessage("Primenumberforcheck"));
		if (Primenumberforcheck.getText().equals(getLocalizedMessage("Primenumberforcheck"))) {
			test.log(LogStatus.PASS, "The Primenumberforcheck String is match : " + Primenumberforcheck.getText());
		} else {
			test.log(LogStatus.FAIL, "The Primenumberforcheck String is not match : " + Primenumberforcheck.getText());
		}
		logger.info("The Primenumberforcheck String is : " + Primenumberforcheck.getText());
		softassert.assertAll();
	}

	@Test(priority = 74, groups = { "StringVerification", "UI" })
	public void verifyPrimenumberStringisdisplayed() throws Exception {
		setTestDesc("VerifyPrimenumberStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Primenumber = modeloptionPage.getPrimenumber();
		softassert.assertEquals(Primenumber.getText(), getLocalizedMessage("Primenumber"));
		if (Primenumber.getText().equals(getLocalizedMessage("Primenumber"))) {
			test.log(LogStatus.PASS, "The Primenumber String is match : " + Primenumber.getText());
		} else {
			test.log(LogStatus.FAIL, "The Primenumber String is not match : " + Primenumber.getText());
		}
		logger.info("The Primenumber String is : " + Primenumber.getText());
		softassert.assertAll();
	}

	@Test(priority = 75, groups = { "StringVerification", "UI" })
	public void verifyCreatebutton1isdisplayed() throws Exception {
		setTestDesc("VerifyCreatebutton1isdisplayed");
		softassert = new SoftAssert();
		UIControl Createbutton1 = modeloptionPage.getCreatebutton1();
		softassert.assertEquals(Createbutton1.getText(), getLocalizedMessage("Createbutton1"));
		if (Createbutton1.getAttribute("value").equals(getLocalizedMessage("Createbutton1"))) {
			test.log(LogStatus.PASS, "The Createbutton1 String is match : " + Createbutton1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Createbutton1 String is not match : " + Createbutton1.getText());
		}
		logger.info("The Createbutton1 String is : " + Createbutton1.getText());
		softassert.assertAll();
	}

	@Test(priority = 76, groups = { "StringVerification", "UI" })
	public void verifyImportbutton1isdisplayed() throws Exception {
		setTestDesc("VerifyImportbutton1isdisplayed");
		softassert = new SoftAssert();
		UIControl Importbutton1 = modeloptionPage.getImportbutton1();
		softassert.assertEquals(Importbutton1.getText(), getLocalizedMessage("Importbutton1"));
		if (Importbutton1.getAttribute("value").equals(getLocalizedMessage("Importbutton1"))) {
			test.log(LogStatus.PASS, "The Importbutton1 String is match : " + Importbutton1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Importbutton1 String is not match : " + Importbutton1.getText());
		}
		logger.info("The Importbutton1 String is : " + Importbutton1.getText());
		softassert.assertAll();
	}

	@Test(priority = 77, groups = { "StringVerification", "UI" })
	public void verifyExportbutton1isdisplayed() throws Exception {
		setTestDesc("VerifyExportbutton1isdisplayed");
		softassert = new SoftAssert();
		UIControl Exportbutton1 = modeloptionPage.getExportbutton1();
		softassert.assertEquals(Exportbutton1.getText(), getLocalizedMessage("Exportbutton1"));
		if (Exportbutton1.getAttribute("value").equals(getLocalizedMessage("Exportbutton1"))) {
			test.log(LogStatus.PASS, "The Exportbutton1 String is match : " + Exportbutton1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Exportbutton1 String is not match : " + Exportbutton1.getText());
		}
		logger.info("The Exportbutton1 String is : " + Exportbutton1.getText());
		softassert.assertAll();
	}

	@Test(priority = 78, groups = { "StringVerification", "UI" })
	public void verifyCreatenewMFPOptionisdisplayed() throws Exception {
		setTestDesc("VerifyCreatenewMFPOptionisdisplayed");
		softassert = new SoftAssert();
		modeloptionPage.getCreatebutton1().click();
		UIControl CreatenewMFPOption = modeloptionPage.getCreatenewMFPOption();
		softassert.assertEquals(CreatenewMFPOption.getText(), getLocalizedMessage("CreatenewMFPOption"));
		if (CreatenewMFPOption.getText().equals(getLocalizedMessage("CreatenewMFPOption"))) {
			test.log(LogStatus.PASS, "The CreatenewMFPOption String is match : " + CreatenewMFPOption.getText());
		} else {
			test.log(LogStatus.FAIL, "The CreatenewMFPOption String is not match : " + CreatenewMFPOption.getText());
		}
		logger.info("The CreatenewMFPOption String is : " + CreatenewMFPOption.getText());
		softassert.assertAll();
	}

	@Test(priority = 79, groups = { "StringVerification", "UI" })
	public void verifyOptionIDisdisplayed() throws Exception {
		setTestDesc("VerifyOptionIDisdisplayed");
		softassert = new SoftAssert();
		UIControl OptionIDString = modeloptionPage.getOptionIDString();
		softassert.assertEquals(OptionIDString.getText(), getLocalizedMessage("OptionIDString"));
		if (OptionIDString.getText().equals(getLocalizedMessage("OptionIDString"))) {
			test.log(LogStatus.PASS, "The OptionID String is match : " + OptionIDString.getText());
		} else {
			test.log(LogStatus.FAIL, "The OptionID String is not match : " + OptionIDString.getText());
		}
		logger.info("The OptionID String is : " + OptionIDString.getText());
		softassert.assertAll();
	}

	@Test(priority = 80, groups = { "StringVerification", "UI" })
	public void verifyPrefixisdisplayed() throws Exception {
		setTestDesc("VerifyPrefixisdisplayed");
		softassert = new SoftAssert();
		UIControl PrefixString = modeloptionPage.getPrefixString();
		softassert.assertEquals(PrefixString.getText(), getLocalizedMessage("PrefixString"));
		if (PrefixString.getText().equals(getLocalizedMessage("PrefixString"))) {
			test.log(LogStatus.PASS, "The Prefix String is match : " + PrefixString.getText());
		} else {
			test.log(LogStatus.FAIL, "The Prefix String is not match : " + PrefixString.getText());
		}
		logger.info("The Prefix String is : " + PrefixString.getText());
		softassert.assertAll();
	}

	@Test(priority = 81, groups = { "StringVerification", "UI" })
	public void verifyPrimenumberforcheck1Stringisdisplayed() throws Exception {
		setTestDesc("VerifyPrimenumberforcheck1Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Primenumberforcheck1 = modeloptionPage.getPrimenumberforcheck1();
		softassert.assertEquals(Primenumberforcheck1.getText(), getLocalizedMessage("Primenumberforcheck1"));
		if (Primenumberforcheck1.getText().equals(getLocalizedMessage("Primenumberforcheck1"))) {
			test.log(LogStatus.PASS, "The Primenumberforcheck String is match : " + Primenumberforcheck1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Primenumberforcheck String is not match : " + Primenumberforcheck1.getText());
		}
		logger.info("The Primenumberforcheck String is : " + Primenumberforcheck1.getText());
		softassert.assertAll();
	}

	@Test(priority = 82, groups = { "StringVerification", "UI" })
	public void verifyPrimenumber1Stringisdisplayed() throws Exception {
		setTestDesc("VerifyPrimenumberStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Primenumber1 = modeloptionPage.getPrimenumber1();
		softassert.assertEquals(Primenumber1.getText(), getLocalizedMessage("Primenumber1"));
		if (Primenumber1.getText().equals(getLocalizedMessage("Primenumber1"))) {
			test.log(LogStatus.PASS, "The Primenumber String is match : " + Primenumber1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Primenumber String is not match : " + Primenumber1.getText());
		}
		logger.info("The Primenumber String is : " + Primenumber1.getText());
		softassert.assertAll();
	}

	@Test(priority = 83, groups = { "StringVerification", "UI" })
	public void verifyOptionNumberStringisdisplayed() throws Exception {
		setTestDesc("VerifyOptionNumberStringisdisplayed");
		softassert = new SoftAssert();
		UIControl OptionNumber = modeloptionPage.getOptionNumber();
		softassert.assertEquals(OptionNumber.getText(), getLocalizedMessage("OptionNumber"));
		if (OptionNumber.getText().equals(getLocalizedMessage("OptionNumber"))) {
			test.log(LogStatus.PASS, "The OptionNumber String is match : " + OptionNumber.getText());
		} else {
			test.log(LogStatus.FAIL, "The OptionNumber String is not match : " + OptionNumber.getText());
		}
		logger.info("The OptionNumber String is : " + OptionNumber.getText());
		softassert.assertAll();
	}

	@Test(priority = 84, groups = { "StringVerification", "UI" })
	public void verifyStatus1Stringisdisplayed() throws Exception {
		setTestDesc("VerifyStatus1Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Status1 = modeloptionPage.getStatus1();
		softassert.assertEquals(Status1.getText(), getLocalizedMessage("Status1"));
		if (Status1.getText().equals(getLocalizedMessage("Status1"))) {
			test.log(LogStatus.PASS, "The Status String is match : " + Status1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Status String is not match : " + Status1.getText());
		}
		logger.info("The Status String is : " + Status1.getText());
		softassert.assertAll();
	}

	@Test(priority = 85, groups = { "StringVerification", "UI" })
	public void verifyStartdate1Stringisdisplayed() throws Exception {
		setTestDesc("VerifyStartdate1Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Startdate2 = modeloptionPage.getStartdate2();
		softassert.assertEquals(Startdate2.getText(), getLocalizedMessage("Startdate2"));
		if (Startdate2.getText().equals(getLocalizedMessage("Startdate2"))) {
			test.log(LogStatus.PASS, "The Startdate String is match : " + Startdate2.getText());
		} else {
			test.log(LogStatus.FAIL, "The Startdate String is not match : " + Startdate2.getText());
		}
		logger.info("The Startdate String is : " + Startdate2.getText());
		softassert.assertAll();
	}

	@Test(priority = 86, groups = { "StringVerification", "UI" })
	public void verifyEnddate2isDisplayed() throws Exception {
		setTestDesc("VerifyEnddate2isDisplayed");
		softassert = new SoftAssert();
		UIControl Enddate2 = modeloptionPage.getEnddate2();
		softassert.assertEquals(Enddate2.getText(), getLocalizedMessage("Enddate2"));
		if (Enddate2.getText().equals(getLocalizedMessage("Enddate2"))) {
			test.log(LogStatus.PASS, "The Enddate string is match : " + Enddate2.getText());
		} else {
			test.log(LogStatus.FAIL, "The Enddate string is not match : " + Enddate2.getText());
		}
		logger.info("The Enddate string is : " + Enddate2.getText());
		softassert.assertAll();
	}

	@Test(priority = 87, groups = { "StringVerification", "UI" })
	public void verifyUsertypeStringisDisplayed() throws Exception {
		setTestDesc("VerifyUsertypeStringisDisplayed");
		softassert = new SoftAssert();
		UIControl Usertype = modeloptionPage.getUsertype();
		softassert.assertEquals(Usertype.getText(), getLocalizedMessage("Usertype1"));
		if (Usertype.getText().equals(getLocalizedMessage("Usertype1"))) {
			test.log(LogStatus.PASS, "The Usertype string is match : " + Usertype.getText());
		} else {
			test.log(LogStatus.FAIL, "The Usertype string is not match : " + Usertype.getText());
		}
		logger.info("The Usertype string is : " + Usertype.getText());
		softassert.assertAll();
	}

	@Test(priority = 88, groups = { "StringVerification", "UI" })
	public void verifyCreateStringisDisplayed() throws Exception {
		setTestDesc("VerifyCreateStringisDisplayed");
		softassert = new SoftAssert();
		UIControl Create = modeloptionPage.getCreate();
		softassert.assertEquals(Create.getAttribute("value"), getLocalizedMessage("Create"));
		if (Create.getAttribute("value").equals(getLocalizedMessage("Create"))) {
			test.log(LogStatus.PASS, "The Create string is match : " + Create.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The Create string is not match : " + Create.getAttribute("value"));
		}
		logger.info("The Create string is : " + Create.getAttribute("value"));
		softassert.assertAll();
	}

	@Test(priority = 89, groups = { "StringVerification", "UI" })
	public void verifyCancelStringisDisplayed() throws Exception {
		setTestDesc("VerifyCancelStringisDisplayed");
		softassert = new SoftAssert();
		UIControl Cancel1 = modeloptionPage.getCancel1();
		softassert.assertEquals(Cancel1.getText(), getLocalizedMessage("Cancel1"));
		if (Cancel1.getText().equals(getLocalizedMessage("Cancel1"))) {
			test.log(LogStatus.PASS, "The Cancel1 string is match : " + Cancel1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Cancel1 string is not match : " + Cancel1.getText());
		}
		logger.info("The Cancel1 string is : " + Cancel1.getText());
		softassert.assertAll();
		modeloptionPage.getCancel1().click();
	}

	@Test(priority = 90, groups = { "StringVerification", "UI" })
	public void verifyImportMFPOptionfromCSVStringisDisplayed() throws Exception {
		setTestDesc("VerifyImportMFPOptionfromCSVStringisDisplayed");
		softassert = new SoftAssert();
		modeloptionPage.getImportbutton1().click();
		UIControl ImportMFPOption = modeloptionPage.getImportMFPOption();
		softassert.assertEquals(ImportMFPOption.getText(), getLocalizedMessage("ImportMFPOption"));
		if (ImportMFPOption.getText().equals(getLocalizedMessage("ImportMFPOption"))) {
			test.log(LogStatus.PASS, "The ImportMFPOption string is match : " + ImportMFPOption.getText());
		} else {
			test.log(LogStatus.FAIL, "The ImportMFPOption string is not match : " + ImportMFPOption.getText());
		}
		logger.info("The ImportMFPOption string is : " + ImportMFPOption.getText());
		softassert.assertAll();
	}

	@Test(priority = 91, groups = { "StringVerification", "UI" })
	public void verifySelectfolderandspecifyfoldernameStringisDisplayed() throws Exception {
		setTestDesc("VerifySelectfolderandspecifyCSVfilenameStringisDisplayed");
		softassert = new SoftAssert();
		UIControl Selectfolder = modeloptionPage.getSelectfolder();
		softassert.assertEquals(Selectfolder.getText(), getLocalizedMessage("Selectfolder"));
		if (Selectfolder.getText().equals(getLocalizedMessage("Selectfolder"))) {
			test.log(LogStatus.PASS, "The Selectfolder string is match : " + Selectfolder.getText());
		} else {
			test.log(LogStatus.FAIL, "The Selectfolder string is not match : " + Selectfolder.getText());
		}
		logger.info("The Selectfolder string is : " + Selectfolder.getText());
		softassert.assertAll();
	}

	@Test(priority = 92, groups = { "StringVerification", "UI" })
	public void verifyCSVStringisDisplayed() throws Exception {
		setTestDesc("VerifyCSVStringisDisplayed");
		softassert = new SoftAssert();
		UIControl CSVString = modeloptionPage.getCSVString();
		softassert.assertEquals(CSVString.getText(), getLocalizedMessage("CSVString"));
		if (CSVString.getText().equals(getLocalizedMessage("CSVString"))) {
			test.log(LogStatus.PASS, "The CSVString  is match : " + CSVString.getText());
		} else {
			test.log(LogStatus.FAIL, "The CSVString  is not match : " + CSVString.getText());
		}
		logger.info("The CSV String is : " + CSVString.getText());
		softassert.assertAll();
	}

	@Test(priority = 93, groups = { "StringVerification", "UI" })
	public void verifyImportStringisDisplayed() throws Exception {
		setTestDesc("VerifyImportStringisDisplayed");
		softassert = new SoftAssert();
		UIControl ImportString = modeloptionPage.getImportString();
		softassert.assertEquals(ImportString.getAttribute("value"), getLocalizedMessage("ImportString"));
		if (ImportString.getAttribute("value").equals(getLocalizedMessage("ImportString"))) {
			test.log(LogStatus.PASS, "The ImportString  is match : " + ImportString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The ImportString  is not match : " + ImportString.getAttribute("value"));
		}
		logger.info("The ImportString is : " + ImportString.getAttribute("value"));
		softassert.assertAll();
	}

	@Test(priority = 94, groups = { "StringVerification", "UI" })
	public void verifyCancelbutton1isDisplayed() throws Exception {
		setTestDesc("VerifyCancelbutton1isDisplayed");
		softassert = new SoftAssert();
		UIControl Cancelbutton1 = modeloptionPage.getCancelbutton1();
		softassert.assertEquals(Cancelbutton1.getText(), getLocalizedMessage("Cancelbutton1"));
		if (Cancelbutton1.getText().equals(getLocalizedMessage("Cancelbutton1"))) {
			test.log(LogStatus.PASS, "The Cancelbutton1 String is match : " + Cancelbutton1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Cancelbutton1 String  is not match : " + Cancelbutton1.getText());
		}
		logger.info("The Cancelbutton1 String  is : " + Cancelbutton1.getText());
		softassert.assertAll();
		modeloptionPage.getCancelbutton1().click();
	}

	@Test(priority = 95, groups = { "StringVerification", "UI" })
	public void verifyExportMFPOptiontoCSVStringisdisplayed() throws Exception {
		setTestDesc("VerifyExportMFPOptiontoCSVStringisdisplayed");
		softassert = new SoftAssert();
		modeloptionPage.getExportbutton1().click();
		UIControl ExportMFPOption = modeloptionPage.getExportMFPOption();
		softassert.assertEquals(ExportMFPOption.getText(), getLocalizedMessage("ExportMFPOption"));
		if (ExportMFPOption.getText().equals(getLocalizedMessage("ExportMFPOption"))) {
			test.log(LogStatus.PASS, "The ExportMFPOption String  is match : " + ExportMFPOption.getText());
		} else {
			test.log(LogStatus.FAIL, "The ExportMFPOption String  is not match : " + ExportMFPOption.getText());
		}
		logger.info("The ExportMFPOption String is : " + ExportMFPOption.getText());
		softassert.assertAll();
	}

	@Test(priority = 96, groups = { "StringVerification", "UI" })
	public void verifyExportbuttonStringisdisplayed() throws Exception {
		setTestDesc("VerifyExportbuttonStringisdisplayed");
		softassert = new SoftAssert();
		UIControl ExportbuttonString = modeloptionPage.getExportbuttonString();
		softassert.assertEquals(ExportbuttonString.getAttribute("value"), getLocalizedMessage("ExportbuttonString"));
		if (ExportbuttonString.getAttribute("value").equals(getLocalizedMessage("ExportbuttonString"))) {
			test.log(LogStatus.PASS, "The ExportbuttonString  is match : " + ExportbuttonString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL,
					"The ExportbuttonString   is not match : " + ExportbuttonString.getAttribute("value"));
		}
		logger.info("The ExportbuttonString is : " + ExportbuttonString.getAttribute("value"));
		softassert.assertAll();
	}

	@Test(priority = 97, groups = { "StringVerification", "UI" })
	public void verifyCancelbutton2Stringisdisplayed() throws Exception {
		setTestDesc("VerifyCancelbutton2Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Cancelbutton = modeloptionPage.getCancelbuttonString();
		softassert.assertEquals(Cancelbutton.getAttribute("value"), getLocalizedMessage("Cancelbutton"));
		if (Cancelbutton.getText().equals(getLocalizedMessage("Cancelbutton"))) {
			test.log(LogStatus.PASS, "The CancelbuttonString  is match : " + Cancelbutton.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The CancelbuttonString   is not match : " + Cancelbutton.getAttribute("value"));
		}
		logger.info("The CancelbuttonString is : " + Cancelbutton.getAttribute("value"));
		softassert.assertAll();
		modeloptionPage.getCancelbutton().click();
	}

	@Test(priority = 98, groups = { "StringVerification", "UI" })
	public void verifyDetailinformationofMFPOptionStringisdisplayed() throws Exception {
		setTestDesc("VerifyDetailinformationofMFPOptionStringisdisplayed");
		softassert = new SoftAssert();
		modeloptionPage.getMFPOption2().click();
		UIControl Detailinformation = modeloptionPage.getDetailinformation();
		softassert.assertEquals(Detailinformation.getText(), getLocalizedMessage("Detailinformation"));
		if (Detailinformation.getText().equals(getLocalizedMessage("Detailinformation"))) {
			test.log(LogStatus.PASS, "The DetailinformationString  is match : " + Detailinformation.getText());
		} else {
			test.log(LogStatus.FAIL, "The DetailinformationString   is not match : " + Detailinformation.getText());
		}
		logger.info("The DetailinformationString is : " + Detailinformation.getText());
		softassert.assertAll();
	}

	@Test(priority = 99, groups = { "StringVerification", "UI" })
	public void verifyOptionID1Stringisdisplayed() throws Exception {
		setTestDesc("VerifyOptionID1Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl OptionID1 = modeloptionPage.getOptionID1();
		softassert.assertEquals(OptionID1.getText(), getLocalizedMessage("OptionID1"));
		if (OptionID1.getText().equals(getLocalizedMessage("OptionID1"))) {
			test.log(LogStatus.PASS, "The OptionID1String  is match : " + OptionID1.getText());
		} else {
			test.log(LogStatus.FAIL, "The OptionID1String   is not match : " + OptionID1.getText());
		}
		logger.info("The OptionID1String is : " + OptionID1.getText());
		softassert.assertAll();
	}

	@Test(priority = 100, groups = { "StringVerification", "UI" })
	public void verifyPrefix1Stringisdisplayed() throws Exception {
		setTestDesc("VerifyPrefix1Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Prefix1 = modeloptionPage.getPrefix1();
		softassert.assertEquals(Prefix1.getText(), getLocalizedMessage("Prefix1"));
		if (Prefix1.getText().equals(getLocalizedMessage("Prefix1"))) {
			test.log(LogStatus.PASS, "The Prefix1String  is match : " + Prefix1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Prefix1String   is not match : " + Prefix1.getText());
		}
		logger.info("The Prefix1String is : " + Prefix1.getText());
		softassert.assertAll();
	}

	@Test(priority = 101, groups = { "StringVerification", "UI" })
	public void verifyPrimenumberforcheck2Stringisdisplayed() throws Exception {
		setTestDesc("VerifyPrimenumberforcheck2Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Primenumberforcheck2 = modeloptionPage.getPrimenumberforcheck2();
		softassert.assertEquals(Primenumberforcheck2.getText(), getLocalizedMessage("Primenumberforcheck2"));
		if (Primenumberforcheck2.getText().equals(getLocalizedMessage("Prefix1"))) {
			test.log(LogStatus.PASS, "The Primenumberforcheck2String  is match : " + Primenumberforcheck2.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The Primenumberforcheck2String   is not match : " + Primenumberforcheck2.getText());
		}
		logger.info("The Primenumberforcheck2 String is : " + Primenumberforcheck2.getText());
		softassert.assertAll();
	}

	@Test(priority = 102, groups = { "StringVerification", "UI" })
	public void verifyPrimenumber2Stringisdisplayed() throws Exception {
		setTestDesc("VerifyPrimenumberforcheck2Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Primenumber2 = modeloptionPage.getPrimenumber2();
		softassert.assertEquals(Primenumber2.getText(), getLocalizedMessage("Primenumber2"));
		if (Primenumber2.getText().equals(getLocalizedMessage("Primenumber2"))) {
			test.log(LogStatus.PASS, "The Primenumber2String  is match : " + Primenumber2.getText());
		} else {
			test.log(LogStatus.FAIL, "The Primenumber2String   is not match : " + Primenumber2.getText());
		}
		logger.info("The Primenumber2 String is : " + Primenumber2.getText());
		softassert.assertAll();
	}

	@Test(priority = 103, groups = { "StringVerification", "UI" })
	public void verifyOptionnumberStringisdisplayed() throws Exception {
		setTestDesc("VerifyOptionnumberStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Optionnumber1 = modeloptionPage.getOptionnumber1();
		softassert.assertEquals(Optionnumber1.getText(), getLocalizedMessage("Optionnumber1"));
		if (Optionnumber1.getText().equals(getLocalizedMessage("Optionnumber1"))) {
			test.log(LogStatus.PASS, "The Optionnumber1String  is match : " + Optionnumber1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Optionnumber1String   is not match : " + Optionnumber1.getText());
		}
		logger.info("The Optionnumber1 String is : " + Optionnumber1.getText());
		softassert.assertAll();
	}

	@Test(priority = 104, groups = { "StringVerification", "UI" })
	public void verifyStatus2Stringisdisplayed() throws Exception {
		setTestDesc("VerifyStatus2Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Status2 = modeloptionPage.getStatus2();
		softassert.assertEquals(Status2.getText(), getLocalizedMessage("Status2"));
		if (Status2.getText().equals(getLocalizedMessage("Status2"))) {
			test.log(LogStatus.PASS, "The Status2String  is match : " + Status2.getText());
		} else {
			test.log(LogStatus.FAIL, "The Status2String   is not match : " + Status2.getText());
		}
		logger.info("The Status2 String is : " + Status2.getText());
		softassert.assertAll();
	}

	@Test(priority = 105, groups = { "StringVerification", "UI" })
	public void verifyStartdate2Stringisdisplayed() throws Exception {
		setTestDesc("VerifyStartdate2Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Startdate3 = modeloptionPage.getStartdate3();
		softassert.assertEquals(Startdate3.getText(), getLocalizedMessage("Startdate3"));
		if (Startdate3.getText().equals(getLocalizedMessage("Startdate3"))) {
			test.log(LogStatus.PASS, "The Startdate3String  is match : " + Startdate3.getText());
		} else {
			test.log(LogStatus.FAIL, "The Startdate3String   is not match : " + Startdate3.getText());
		}
		logger.info("The Startdate3 String is : " + Startdate3.getText());
		softassert.assertAll();
	}

	@Test(priority = 106, groups = { "StringVerification", "UI" })
	public void verifyEnddate2Stringisdisplayed() throws Exception {
		setTestDesc("VerifyEnddate2Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Enddate3 = modeloptionPage.getEnddate3();
		softassert.assertEquals(Enddate3.getText(), getLocalizedMessage("Enddate3"));
		if (Enddate3.getText().equals(getLocalizedMessage("Enddate3"))) {
			test.log(LogStatus.PASS, "The Enddate3String  is match : " + Enddate3.getText());
		} else {
			test.log(LogStatus.FAIL, "The Enddate3String   is not match : " + Enddate3.getText());
		}
		logger.info("The Enddate3 String is : " + Enddate3.getText());
		softassert.assertAll();
	}

	@Test(priority = 107, groups = { "StringVerification", "UI" })
	public void verifyUsertypeStringisdisplayed() throws Exception {
		setTestDesc("VerifyUsertypeStringisdisplayed");
		softassert = new SoftAssert();
		UIControl UsertypeString = modeloptionPage.getUsertypeString();
		softassert.assertEquals(UsertypeString.getText(), getLocalizedMessage("UsertypString"));
		if (UsertypeString.getText().equals(getLocalizedMessage("UsertypString"))) {
			test.log(LogStatus.PASS, "The UsertypeString  is match : " + UsertypeString.getText());
		} else {
			test.log(LogStatus.FAIL, "The UsertypeString   is not match : " + UsertypeString.getText());
		}
		logger.info("The UsertypeString String is : " + UsertypeString.getText());
		softassert.assertAll();
	}

	@Test(priority = 108, groups = { "StringVerification", "UI" })
	public void verifyChangebutton1Stringisdisplayed() throws Exception {
		setTestDesc("VerifyChangebutton1Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Changebutton1 = modeloptionPage.getChangebutton1();
		softassert.assertEquals(Changebutton1.getText(), getLocalizedMessage("Changebutton1"));
		if (Changebutton1.getText().equals(getLocalizedMessage("Changebutton1"))) {
			test.log(LogStatus.PASS, "The Changebutton1String  is match : " + Changebutton1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Changebutton1String   is not match : " + Changebutton1.getText());
		}
		logger.info("The Changebutton1String String is : " + Changebutton1.getText());
		softassert.assertAll();
	}

	@Test(priority = 109, groups = { "StringVerification", "UI" })
	public void verifyClosebutton1Stringisdisplayed() throws Exception {
		setTestDesc("VerifyClosebutton1Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Closebutton1 = modeloptionPage.getClosebutton1();
		softassert.assertEquals(Closebutton1.getText(), getLocalizedMessage("Closebutton1"));
		if (Closebutton1.getText().equals(getLocalizedMessage("Closebutton1"))) {
			test.log(LogStatus.PASS, "The Closebutton1String  is match : " + Closebutton1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Closebutton1String   is not match : " + Closebutton1.getText());
		}
		logger.info("The Closebutton1String String is : " + Closebutton1.getText());
		softassert.assertAll();
		modeloptionPage.getChangebutton1().click();
	}

	@Test(priority = 110, groups = { "StringVerification", "UI" })
	public void verifyChangeMFPOptionStringisdisplayed() throws Exception {
		setTestDesc("VerifyChangeMFPOptionStringisdisplayed");
		softassert = new SoftAssert();
		UIControl ChangeMFPOption = modeloptionPage.getChangeMFPOption();
		softassert.assertEquals(ChangeMFPOption.getText(), getLocalizedMessage("ChangeMFPOption"));
		if (ChangeMFPOption.getText().equals(getLocalizedMessage("ChangeMFPOption"))) {
			test.log(LogStatus.PASS, "The ChangeMFPOptionString  is match : " + ChangeMFPOption.getText());
		} else {
			test.log(LogStatus.FAIL, "The ChangeMFPOptionString   is not match : " + ChangeMFPOption.getText());
		}
		logger.info("The ChangeMFPOptionString String is : " + ChangeMFPOption.getText());
		softassert.assertAll();
	}

	@Test(priority = 111, groups = { "StringVerification", "UI" })
	public void verifyCorrectMFPinformationStringisdisplayed() throws Exception {
		setTestDesc("VerifyCorrectMFPinformationStringisdisplayed");
		softassert = new SoftAssert();
		UIControl CorrectMFPinformation = modeloptionPage.getCorrectMFPinformation();
		softassert.assertEquals(CorrectMFPinformation.getText(), getLocalizedMessage("CorrectMFPinformation"));
		if (CorrectMFPinformation.getText().equals(getLocalizedMessage("CorrectMFPinformation"))) {
			test.log(LogStatus.PASS, "The CorrectMFPinformationString  is match : " + CorrectMFPinformation.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The CorrectMFPinformationString   is not match : " + CorrectMFPinformation.getText());
		}
		logger.info("The CorrectMFPinformationString String is : " + CorrectMFPinformation.getText());
		softassert.assertAll();
	}

	@Test(priority = 112, groups = { "StringVerification", "UI" })
	public void verifyOptionID2Stringisdisplayed() throws Exception {
		setTestDesc("VerifyOptionID2Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl OptionID2 = modeloptionPage.getOptionID2();
		softassert.assertEquals(OptionID2.getText(), getLocalizedMessage("OptionID2"));
		if (OptionID2.getText().equals(getLocalizedMessage("OptionID2"))) {
			test.log(LogStatus.PASS, "The OptionID2String  is match : " + OptionID2.getText());
		} else {
			test.log(LogStatus.FAIL, "The OptionID2String   is not match : " + OptionID2.getText());
		}
		logger.info("The OptionID2String String is : " + OptionID2.getText());
		softassert.assertAll();
	}

	@Test(priority = 113, groups = { "StringVerification", "UI" })
	public void verifyPrefix2Stringisdisplayed() throws Exception {
		setTestDesc("VerifyPrefix2Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Prefix2 = modeloptionPage.getPrefix2();
		softassert.assertEquals(Prefix2.getText(), getLocalizedMessage("Prefix2"));
		if (Prefix2.getText().equals(getLocalizedMessage("Prefix2"))) {
			test.log(LogStatus.PASS, "The Prefix2String  is match : " + Prefix2.getText());
		} else {
			test.log(LogStatus.FAIL, "The Prefix2String   is not match : " + Prefix2.getText());
		}
		logger.info("The Prefix2String String is : " + Prefix2.getText());
		softassert.assertAll();
	}

	@Test(priority = 114, groups = { "StringVerification", "UI" })
	public void verifyPrimenumberforcheck3Stringisdisplayed() throws Exception {
		setTestDesc("VerifyPrimenumberforcheck3Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Primenumberforcheck3 = modeloptionPage.getPrimenumberforcheck3();
		softassert.assertEquals(Primenumberforcheck3.getText(), getLocalizedMessage("Primenumberforcheck3"));
		if (Primenumberforcheck3.getText().equals(getLocalizedMessage("Primenumberforcheck3"))) {
			test.log(LogStatus.PASS, "The Primenumberforcheck3String  is match : " + Primenumberforcheck3.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The Primenumberforcheck3String   is not match : " + Primenumberforcheck3.getText());
		}
		logger.info("The Primenumberforcheck3String String is : " + Primenumberforcheck3.getText());
		softassert.assertAll();
	}

	@Test(priority = 115, groups = { "StringVerification", "UI" })
	public void verifyPrimenumber3Stringisdisplayed() throws Exception {
		setTestDesc("VerifyPrimenumber3Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Primenumber3 = modeloptionPage.getPrimenumber3();
		softassert.assertEquals(Primenumber3.getText(), getLocalizedMessage("Primenumber3"));
		if (Primenumber3.getText().equals(getLocalizedMessage("Primenumber3"))) {
			test.log(LogStatus.PASS, "The Primenumber3String  is match : " + Primenumber3.getText());
		} else {
			test.log(LogStatus.FAIL, "The Primenumber3String   is not match : " + Primenumber3.getText());
		}
		logger.info("The Primenumber3String String is : " + Primenumber3.getText());
		softassert.assertAll();
	}

	@Test(priority = 116, groups = { "StringVerification", "UI" })
	public void verifyOptionnumber2Stringisdisplayed() throws Exception {
		setTestDesc("VerifyOptionnumber2Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Optionnumber2 = modeloptionPage.getOptionnumber2();
		softassert.assertEquals(Optionnumber2.getText(), getLocalizedMessage("Optionnumber2"));
		if (Optionnumber2.getText().equals(getLocalizedMessage("Optionnumber2"))) {
			test.log(LogStatus.PASS, "The Optionnumber2String  is match : " + Optionnumber2.getText());
		} else {
			test.log(LogStatus.FAIL, "The Optionnumber2String   is not match : " + Optionnumber2.getText());
		}
		logger.info("The Optionnumber2String String is : " + Optionnumber2.getText());
		softassert.assertAll();
	}

	@Test(priority = 117, groups = { "StringVerification", "UI" })
	public void verifyStatus3Stringisdisplayed() throws Exception {
		setTestDesc("VerifyStatus3Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Status3 = modeloptionPage.getStatus3();
		softassert.assertEquals(Status3.getText(), getLocalizedMessage("Status3"));
		if (Status3.getText().equals(getLocalizedMessage("Status3"))) {
			test.log(LogStatus.PASS, "The Status3String  is match : " + Status3.getText());
		} else {
			test.log(LogStatus.FAIL, "The Status3String   is not match : " + Status3.getText());
		}
		logger.info("The Status3String String is : " + Status3.getText());
		softassert.assertAll();
	}

	@Test(priority = 118, groups = { "StringVerification", "UI" })
	public void verifyStartdate3Stringisdisplayed() throws Exception {
		setTestDesc("VerifyStartdate3Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Startdate4 = modeloptionPage.getStartdate4();
		softassert.assertEquals(Startdate4.getText(), getLocalizedMessage("Startdate4"));
		if (Startdate4.getText().equals(getLocalizedMessage("Startdate4"))) {
			test.log(LogStatus.PASS, "The Startdate4String  is match : " + Startdate4.getText());
		} else {
			test.log(LogStatus.FAIL, "The Startdate4String   is not match : " + Startdate4.getText());
		}
		logger.info("The Startdate4String String is : " + Startdate4.getText());
		softassert.assertAll();
	}

	@Test(priority = 119, groups = { "StringVerification", "UI" })
	public void verifyEnddate4Stringisdisplayed() throws Exception {
		setTestDesc("VerifyEnddate4Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Enddate4 = modeloptionPage.getEnddate4();
		softassert.assertEquals(Enddate4.getText(), getLocalizedMessage("Enddate4"));
		if (Enddate4.getText().equals(getLocalizedMessage("Enddate4"))) {
			test.log(LogStatus.PASS, "The Enddate4String  is match : " + Enddate4.getText());
		} else {
			test.log(LogStatus.FAIL, "The Enddate4String   is not match : " + Enddate4.getText());
		}
		logger.info("The Enddate4String String is : " + Enddate4.getText());
		softassert.assertAll();
	}

	@Test(priority = 120, groups = { "StringVerification", "UI" })
	public void verifyUsertype1Stringisdisplayed() throws Exception {
		setTestDesc("VerifyUsertype1Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Usertype1 = modeloptionPage.getUsertype1();
		softassert.assertEquals(Usertype1.getText(), getLocalizedMessage("Usertype1"));
		if (Usertype1.getText().equals(getLocalizedMessage("Usertype1"))) {
			test.log(LogStatus.PASS, "The Usertype1String  is match : " + Usertype1.getText());
		} else {
			test.log(LogStatus.FAIL, "The Usertype1String   is not match : " + Usertype1.getText());
		}
		logger.info("The Usertype1String String is : " + Usertype1.getText());
		softassert.assertAll();
	}

	@Test(priority = 121, groups = { "StringVerification", "UI" })
	public void verifyUpdatebuttonStringisdisplayed() throws Exception {
		setTestDesc("VerifyUpdatebuttonStringisdisplayed");
		softassert = new SoftAssert();
		UIControl UpdatebuttonString = modeloptionPage.getUpdatebuttonString();
		softassert.assertEquals(UpdatebuttonString.getAttribute("value"), getLocalizedMessage("UpdatebuttonString"));
		if (UpdatebuttonString.getAttribute("value").equals(getLocalizedMessage("UpdatebuttonString"))) {
			test.log(LogStatus.PASS, "The UpdatebuttonString  is match : " + UpdatebuttonString.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL,
					"The UpdatebuttonString   is not match : " + UpdatebuttonString.getAttribute("value"));
		}
		logger.info("The UpdatebuttonString String is : " + UpdatebuttonString.getAttribute("value"));
		softassert.assertAll();
	}

	@Test(priority = 122, groups = { "StringVerification", "UI" })
	public void verifyCancelbutton1Stringisdisplayed() throws Exception {
		setTestDesc("VerifyCancelbutton1Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Cancelbutton2 = modeloptionPage.getCancelbutton2();
		softassert.assertEquals(Cancelbutton2.getText(), getLocalizedMessage("Cancelbutton2"));
		if (Cancelbutton2.getText().equals(getLocalizedMessage("Cancelbutton2"))) {
			test.log(LogStatus.PASS, "The Cancelbutton2String  is match : " + Cancelbutton2.getText());
		} else {
			test.log(LogStatus.FAIL, "The Cancelbutton2String   is not match : " + Cancelbutton2.getText());
		}
		logger.info("The Cancelbutton2String String is : " + Cancelbutton2.getText());
		softassert.assertAll();
		modeloptionPage.getCancelbutton2().click();
	}

	@Test(priority = 123, groups = { "StringVerification", "UI" })
	public void verifyPleaseselectdateStringisdisplayed() throws Exception {
		setTestDesc("VerifyPleaseselectdateStringisdisplayed");
		softassert = new SoftAssert();
		modeloptionPage.getUsageReport().click();
		UIControl selectdateString = modeloptionPage.getselectdateString();
		softassert.assertEquals(selectdateString.getText(), getLocalizedMessage("selectdateString"));
		if (selectdateString.getText().equals(getLocalizedMessage("selectdateString"))) {
			test.log(LogStatus.PASS, "The selectdateString is match : " + selectdateString.getText());
		} else {
			test.log(LogStatus.FAIL, "The selectdateString   is not match : " + selectdateString.getText());
		}
		logger.info("The selectdateString String is : " + selectdateString.getText());
		softassert.assertAll();
	}

	@Test(priority = 124, groups = { "StringVerification", "UI" })
	public void verifyStartdate5Stringisdisplayed() throws Exception {
		setTestDesc("VerifyStartdate5Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Startdate5 = modeloptionPage.getStartdate5();
		softassert.assertEquals(Startdate5.getText(), getLocalizedMessage("Startdate5"));
		if (Startdate5.getText().equals(getLocalizedMessage("Startdate5"))) {
			test.log(LogStatus.PASS, "The StartdateString is match : " + Startdate5.getText());
		} else {
			test.log(LogStatus.FAIL, "The StartdateString   is not match : " + Startdate5.getText());
		}
		logger.info("The StartdateString String is : " + Startdate5.getText());
		softassert.assertAll();
	}

	@Test(priority = 125, groups = { "StringVerification", "UI" })
	public void verifyEnddate5Stringisdisplayed() throws Exception {
		setTestDesc("VerifyEnddate5Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Enddate5 = modeloptionPage.getEnddate5();
		softassert.assertEquals(Enddate5.getText(), getLocalizedMessage("Enddate5"));
		if (Enddate5.getText().equals(getLocalizedMessage("Enddate5"))) {
			test.log(LogStatus.PASS, "The EnddateString is match : " + Enddate5.getText());
		} else {
			test.log(LogStatus.FAIL, "The EnddateString   is not match : " + Enddate5.getText());
		}
		logger.info("The EnddateString String is : " + Enddate5.getText());
		softassert.assertAll();
	}

	@Test(priority = 126, groups = { "StringVerification", "UI" })
	public void verifyReportStringisdisplayed() throws Exception {
		setTestDesc("VerifyReportStringisdisplayed");
		softassert = new SoftAssert();
		UIControl ReportString = modeloptionPage.getReportString();
		softassert.assertEquals(ReportString.getText(), getLocalizedMessage("ReportString"));
		if (ReportString.getText().equals(getLocalizedMessage("ReportString"))) {
			test.log(LogStatus.PASS, "The ReportStringString is match : " + ReportString.getText());
		} else {
			test.log(LogStatus.FAIL, "The ReportStringString   is not match : " + ReportString.getText());
		}
		logger.info("The ReportStringString  is : " + ReportString.getText());
		softassert.assertAll();
		modeloptionPage.getReportString().click();
	}

	@Test(priority = 127, groups = { "StringVerification", "UI" })
	public void verifydateStringisdisplayed() throws Exception {
		setTestDesc("VerifydateStringisdisplayed");
		softassert = new SoftAssert();
		UIControl date = modeloptionPage.getdate();
		softassert.assertEquals(date.getText(), getLocalizedMessage("date"));
		if (date.getText().equals(getLocalizedMessage("date"))) {
			test.log(LogStatus.PASS, "The dateString is match : " + date.getText());
		} else {
			test.log(LogStatus.FAIL, "The dateString   is not match : " + date.getText());
		}
		logger.info("The dateString  is : " + date.getText());
		softassert.assertAll();
	}

	@Test(priority = 128, groups = { "StringVerification", "UI" })
	public void verifyNumberofaccessesStringisdisplayed() throws Exception {
		setTestDesc("VerifyNumberofaccessesStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Numberofaccesses = modeloptionPage.getNumberofaccesses();
		softassert.assertEquals(Numberofaccesses.getText(), getLocalizedMessage("Numberofaccesses"));
		if (Numberofaccesses.getText().equals(getLocalizedMessage("Numberofaccesses"))) {
			test.log(LogStatus.PASS, "The NumberofaccessesString is match : " + Numberofaccesses.getText());
		} else {
			test.log(LogStatus.FAIL, "The NumberofaccessesString   is not match : " + Numberofaccesses.getText());
		}
		logger.info("The NumberofaccessesString  is : " + Numberofaccesses.getText());
		softassert.assertAll();
	}

	@Test(priority = 129, groups = { "StringVerification", "UI" })
	public void verifyNumberofproductkeyissueStringisdisplayed() throws Exception {
		setTestDesc("VerifyNumberofproductkeyissueStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Numberofproductkeyissue = modeloptionPage.getNumberofproductkeyissue();
		softassert.assertEquals(Numberofproductkeyissue.getText(), getLocalizedMessage("Numberofproductkeyissue"));
		if (Numberofproductkeyissue.getText().equals(getLocalizedMessage("Numberofproductkeyissue"))) {
			test.log(LogStatus.PASS,
					"The NumberofproductkeyissueString is match : " + Numberofproductkeyissue.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The NumberofproductkeyissueString   is not match : " + Numberofproductkeyissue.getText());
		}
		logger.info("The NumberofproductkeyissueString  is : " + Numberofproductkeyissue.getText());
		softassert.assertAll();
	}

	@Test(priority = 130, groups = { "StringVerification", "UI" })
	public void verifyInquiriesStringisdisplayed() throws Exception {
		setTestDesc("VerifyInquiriesStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Inquiries = modeloptionPage.getInquiries();
		softassert.assertEquals(Inquiries.getText(), getLocalizedMessage("Inquiries"));
		if (Inquiries.getText().equals(getLocalizedMessage("Inquiries"))) {
			test.log(LogStatus.PASS, "The InquiriesString is match : " + Inquiries.getText());
		} else {
			test.log(LogStatus.FAIL, "The InquiriesString   is not match : " + Inquiries.getText());
		}
		logger.info("The InquiriesString  is : " + Inquiries.getText());
		softassert.assertAll();
	}

	@Test(priority = 131, groups = { "StringVerification", "UI" })
	public void verifyReissueStringisdisplayed() throws Exception {
		setTestDesc("VerifyReissueStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Reissue = modeloptionPage.getReissue();
		softassert.assertEquals(Reissue.getText(), getLocalizedMessage("Reissue"));
		if (Reissue.getText().equals(getLocalizedMessage("Reissue"))) {
			test.log(LogStatus.PASS, "The ReissueString is match : " + Reissue.getText());
		} else {
			test.log(LogStatus.FAIL, "The ReissuesString   is not match : " + Reissue.getText());
		}
		logger.info("The ReissueString  is : " + Reissue.getText());
		softassert.assertAll();
	}

	@Test(priority = 132, groups = { "StringVerification", "UI" })
	public void verifyReissueenquirybyemailStringisdisplayed() throws Exception {
		setTestDesc("VerifyReissueenquirybyemailStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Reissueenquirybyemail = modeloptionPage.getReissueenquirybyemail();
		softassert.assertEquals(Reissueenquirybyemail.getText(), getLocalizedMessage("Reissueenquirybyemail"));
		if (Reissueenquirybyemail.getText().equals(getLocalizedMessage("Reissueenquirybyemail"))) {
			test.log(LogStatus.PASS, "The ReissueenquirybyemailString is match : " + Reissueenquirybyemail.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The ReissueenquirybyemailString   is not match : " + Reissueenquirybyemail.getText());
		}
		logger.info("The ReissueenquirybyemailString  is : " + Reissueenquirybyemail.getText());
		softassert.assertAll();
	}

	@Test(priority = 133, groups = { "StringVerification", "UI" })
	public void verifyInquiryaboutissueerrorStringisdisplayed() throws Exception {
		setTestDesc("VerifyInquiryaboutissueerrorStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Inquiryaboutissueerror = modeloptionPage.getInquiryaboutissueerror();
		softassert.assertEquals(Inquiryaboutissueerror.getText(), getLocalizedMessage("Inquiryaboutissueerror"));
		if (Inquiryaboutissueerror.getText().equals(getLocalizedMessage("Inquiryaboutissueerror"))) {
			test.log(LogStatus.PASS, "The InquiryaboutissueerrorString is match : " + Inquiryaboutissueerror.getText());
		} else {
			test.log(LogStatus.FAIL,
					"The InquiryaboutissueerrorString   is not match : " + Inquiryaboutissueerror.getText());
		}
		logger.info("The InquiryaboutissueerrorString  is : " + Inquiryaboutissueerror.getText());
		softassert.assertAll();
	}

	@Test(priority = 134, groups = { "StringVerification", "UI" })
	public void verifyInquiryaboutusageStringisdisplayed() throws Exception {
		setTestDesc("VerifyInquiryaboutusageStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Inquiryaboutusage = modeloptionPage.getInquiryaboutusage();
		softassert.assertEquals(Inquiryaboutusage.getText(), getLocalizedMessage("Inquiryaboutusage"));
		if (Inquiryaboutusage.getText().equals(getLocalizedMessage("Inquiryaboutusage"))) {
			test.log(LogStatus.PASS, "The InquiryaboutusageString is match : " + Inquiryaboutusage.getText());
		} else {
			test.log(LogStatus.FAIL, "The InquiryaboutusageString   is not match : " + Inquiryaboutusage.getText());
		}
		logger.info("The InquiryaboutusageString  is : " + Inquiryaboutusage.getText());
		softassert.assertAll();
	}

	@Test(priority = 135, groups = { "StringVerification", "UI" })
	public void verifyBugfixingrequestStringisdisplayed() throws Exception {
		setTestDesc("VerifyBugfixingrequestStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Bugfixingrequest = modeloptionPage.getBugfixingrequest();
		softassert.assertEquals(Bugfixingrequest.getText(), getLocalizedMessage("Bugfixingrequest"));
		if (Bugfixingrequest.getText().equals(getLocalizedMessage("Bugfixingrequest"))) {
			test.log(LogStatus.PASS, "The BugfixingrequestString is match : " + Bugfixingrequest.getText());
		} else {
			test.log(LogStatus.FAIL, "The BugfixingrequestString   is not match : " + Bugfixingrequest.getText());
		}
		logger.info("The BugfixingrequestString  is : " + Bugfixingrequest.getText());
		softassert.assertAll();
	}

	@Test(priority = 136, groups = { "StringVerification", "UI" })
	public void verifyOtherenquiriesStringisdisplayed() throws Exception {
		setTestDesc("VerifyOtherenquiriesStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Otherenquiries = modeloptionPage.getOtherenquiries();
		softassert.assertEquals(Otherenquiries.getText(), getLocalizedMessage("Otherenquiries"));
		if (Otherenquiries.getText().equals(getLocalizedMessage("Otherenquiries"))) {
			test.log(LogStatus.PASS, "The OtherenquiriestString is match : " + Otherenquiries.getText());
		} else {
			test.log(LogStatus.FAIL, "The OtherenquiriesString   is not match : " + Otherenquiries.getText());
		}
		logger.info("The OtherenquiriesString  is : " + Otherenquiries.getText());
		softassert.assertAll();
	}

	@Test(priority = 137, groups = { "StringVerification", "UI" })
	public void verifyExprorttoCSVbuttonStringisdisplayed() throws Exception {
		setTestDesc("VerifyExprorttoCSVbuttonStringisdisplayed");
		softassert = new SoftAssert();
		UIControl ExprorttoCSVbutton = modeloptionPage.getExprorttoCSVbutton();
		softassert.assertEquals(ExprorttoCSVbutton.getText(), getLocalizedMessage("ExprorttoCSVbutton"));
		if (ExprorttoCSVbutton.getText().equals(getLocalizedMessage("ExprorttoCSVbutton"))) {
			test.log(LogStatus.PASS, "The ExprorttoCSVbuttonString is match : " + ExprorttoCSVbutton.getText());
		} else {
			test.log(LogStatus.FAIL, "The ExprorttoCSVbuttonString   is not match : " + ExprorttoCSVbutton.getText());
		}
		logger.info("The ExprorttoCSVbuttonString  is : " + ExprorttoCSVbutton.getText());
		softassert.assertAll();
		modeloptionPage.getExprorttoCSVbutton().click();
	}

	@Test(priority = 138, groups = { "StringVerification", "UI" })
	public void verifyExprortreportStringisdisplayed() throws Exception {
		setTestDesc("VerifyExprortreportStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Exprortreport = modeloptionPage.getExprortreport();
		softassert.assertEquals(Exprortreport.getText(), getLocalizedMessage("Exprortreport"));
		if (Exprortreport.getText().equals(getLocalizedMessage("Exprortreport"))) {
			test.log(LogStatus.PASS, "The ExprortreportString is match : " + Exprortreport.getText());
		} else {
			test.log(LogStatus.FAIL, "The ExprortreportString   is not match : " + Exprortreport.getText());
		}
		logger.info("The ExprortreportString  is : " + Exprortreport.getText());
		softassert.assertAll();
	}

	@Test(priority = 139, groups = { "StringVerification", "UI" })
	public void verifyExprortbuttonStringisdisplayed() throws Exception {
		setTestDesc("VerifyExprortbuttonStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Exprortbutton = modeloptionPage.getExportbutton2();
		softassert.assertEquals(Exprortbutton.getText(), getLocalizedMessage("Exprortbutton"));
		if (Exprortbutton.getText().equals(getLocalizedMessage("Exprortbutton"))) {
			test.log(LogStatus.PASS, "The ExprortbuttonString is match : " + Exprortbutton.getText());
		} else {
			test.log(LogStatus.FAIL, "The ExprortbuttonString   is not match : " + Exprortbutton.getText());
		}
		logger.info("The ExprortbuttonString  is : " + Exprortbutton.getText());
		softassert.assertAll();
	}

	@Test(priority = 140, groups = { "StringVerification", "UI" })
	public void verifyCancelbutton3Stringisdisplayed() throws Exception {
		setTestDesc("VerifyCancelbutton3Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Cancelbutton3 = modeloptionPage.getCancelbutton3();
		softassert.assertEquals(Cancelbutton3.getAttribute("value"), getLocalizedMessage("Cancelbutton3"));
		if (Cancelbutton3.getAttribute("value").equals(getLocalizedMessage("Cancelbutton3"))) {
			test.log(LogStatus.PASS, "The CancelbuttonString is match : " + Cancelbutton3.getAttribute("value"));
		} else {
			test.log(LogStatus.FAIL, "The CancelbuttonString   is not match : " + Cancelbutton3.getAttribute("value"));
		}
		logger.info("The CancelbuttonString  is : " + Cancelbutton3.getAttribute("value"));
		softassert.assertAll();
		modeloptionPage.getCancelbutton3().click();
	}

	@Test(priority = 141, groups = { "StringVerification", "UI" })
	public void verifyCancelbutton4Stringisdisplayed() throws Exception {
		setTestDesc("VerifyCancelbutton4Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Cancelbutton4 = modeloptionPage.getCancelbutton4();
		softassert.assertEquals(Cancelbutton4.getText(), getLocalizedMessage("Cancelbutton4"));
		if (Cancelbutton4.getText().equals(getLocalizedMessage("Cancelbutton3"))) {
			test.log(LogStatus.PASS, "The CancelbuttonString is match : " + Cancelbutton4.getText());
		} else {
			test.log(LogStatus.FAIL, "The CancelbuttonString   is not match : " + Cancelbutton4.getText());
		}
		logger.info("The CancelbuttonString  is : " + Cancelbutton4.getText());
		softassert.assertAll();
		modeloptionPage.getCancelbutton4().click();
	}

	@Test(priority = 142, groups = { "StringVerification", "UI" })
	public void verifypleaseselectdateStringisdisplayed() throws Exception {
		setTestDesc("VerifypleaseselectdateStringisdisplayed");
		softassert = new SoftAssert();
		modeloptionPage.getReportModelandoption().click();
		UIControl pleaseselectdate = modeloptionPage.getpleaseselectdate();
		softassert.assertEquals(pleaseselectdate.getText(), getLocalizedMessage("pleaseselectdate"));
		if (pleaseselectdate.getText().equals(getLocalizedMessage("pleaseselectdate"))) {
			test.log(LogStatus.PASS, "The pleaseselectdateString is match : " + pleaseselectdate.getText());
		} else {
			test.log(LogStatus.FAIL, "The pleaseselectdateString   is not match : " + pleaseselectdate.getText());
		}
		logger.info("The pleaseselectdateString  is : " + pleaseselectdate.getText());
		softassert.assertAll();
	}

	@Test(priority = 142, groups = { "StringVerification", "UI" })
	public void verifyregionStringisdisplayed() throws Exception {
		setTestDesc("VerifyregionStringisdisplayed");
		softassert = new SoftAssert();
		UIControl region = modeloptionPage.getregion();
		softassert.assertEquals(region.getText(), getLocalizedMessage("region1"));
		if (region.getText().equals(getLocalizedMessage("region1"))) {
			test.log(LogStatus.PASS, "The regionString is match : " + region.getText());
		} else {
			test.log(LogStatus.FAIL, "The regionString   is not match : " + region.getText());
		}
		logger.info("The regionString  is : " + region.getText());
		softassert.assertAll();
	}

	@Test(priority = 143, groups = { "StringVerification", "UI" })
	public void verifyStartdate6Stringisdisplayed() throws Exception {
		setTestDesc("VerifyStartdate6Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Startdate6 = modeloptionPage.getStartdate6();
		softassert.assertEquals(Startdate6.getText(), getLocalizedMessage("Startdate6"));
		if (Startdate6.getText().equals(getLocalizedMessage("Startdate6"))) {
			test.log(LogStatus.PASS, "The Startdate6String is match : " + Startdate6.getText());
		} else {
			test.log(LogStatus.FAIL, "The Startdate6String   is not match : " + Startdate6.getText());
		}
		logger.info("The Startdate6String  is : " + Startdate6.getText());
		softassert.assertAll();
	}

	@Test(priority = 144, groups = { "StringVerification", "UI" })
	public void verifyEnddate6Stringisdisplayed() throws Exception {
		setTestDesc("VerifyEnddate6Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Enddate6 = modeloptionPage.getEnddate6();
		softassert.assertEquals(Enddate6.getText(), getLocalizedMessage("Enddate6"));
		if (Enddate6.getText().equals(getLocalizedMessage("Enddate6"))) {
			test.log(LogStatus.PASS, "The EnddateString is match : " + Enddate6.getText());
		} else {
			test.log(LogStatus.FAIL, "The EnddateString   is not match : " + Enddate6.getText());
		}
		logger.info("The EnddateString  is : " + Enddate6.getText());
		softassert.assertAll();
	}

	@Test(priority = 145, groups = { "StringVerification", "UI" })
	public void verifyUsagebuttonStringisdisplayed() throws Exception {
		setTestDesc("VerifyUsagebuttonStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Usagebutton = modeloptionPage.getUsagebutton();
		softassert.assertEquals(Usagebutton.getText(), getLocalizedMessage("Usagebutton"));
		if (Usagebutton.getText().equals(getLocalizedMessage("Usagebutton"))) {
			test.log(LogStatus.PASS, "The UsagebuttonString is match : " + Usagebutton.getText());
		} else {
			test.log(LogStatus.FAIL, "The UsagebuttonString   is not match : " + Usagebutton.getText());
		}
		logger.info("The UsagebuttonString  is : " + Usagebutton.getText());
		softassert.assertAll();
		modeloptionPage.getUsagebutton().click();
	}

	@Test(priority = 146, groups = { "StringVerification", "UI" })
	public void verifyReportofissuerMFPModelandMFPOptionStringisdisplayed() throws Exception {
		setTestDesc("VerifyReportofissuerMFPModelandMFPOptionStringisdisplayed");
		softassert = new SoftAssert();
		UIControl ReportofissuerMFPModelandMFPOption = modeloptionPage.getReportofissuerMFPModelandMFPOption();
		softassert.assertEquals(ReportofissuerMFPModelandMFPOption.getText(),
				getLocalizedMessage("ReportofissuerMFPModelandMFPOption"));
		if (ReportofissuerMFPModelandMFPOption.getText()
				.equals(getLocalizedMessage("ReportofissuerMFPModelandMFPOption"))) {
			test.log(LogStatus.PASS, "The ReportofissuerMFPModelandMFPOptionString is match : "
					+ ReportofissuerMFPModelandMFPOption.getText());
		} else {
			test.log(LogStatus.FAIL, "The ReportofissuerMFPModelandMFPOptionString   is not match : "
					+ ReportofissuerMFPModelandMFPOption.getText());
		}
		logger.info(
				"The ReportofissuerMFPModelandMFPOptionString  is : " + ReportofissuerMFPModelandMFPOption.getText());
		softassert.assertAll();
	}

	@Test(priority = 147, groups = { "StringVerification", "UI" })
	public void verifyIndexStringisdisplayed() throws Exception {
		setTestDesc("VerifyIndexStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Index = modeloptionPage.getIndex();
		softassert.assertEquals(Index.getText(), getLocalizedMessage("Index"));
		if (Index.getText().equals(getLocalizedMessage("Index"))) {
			test.log(LogStatus.PASS, "The IndexString is match : " + Index.getText());
		} else {
			test.log(LogStatus.FAIL, "The IndexString   is not match : " + Index.getText());
		}
		logger.info("The IndexString  is : " + Index.getText());
		softassert.assertAll();
	}

	@Test(priority = 148, groups = { "StringVerification", "UI" })
	public void verifyModelorseriesStringisdisplayed() throws Exception {
		setTestDesc("VerifyModelorseriesStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Modelorseries = modeloptionPage.getModelorseries();
		softassert.assertEquals(Modelorseries.getText(), getLocalizedMessage("Modelorseries"));
		if (Modelorseries.getText().equals(getLocalizedMessage("Modelorseries"))) {
			test.log(LogStatus.PASS, "The ModelorseriesString is match : " + Modelorseries.getText());
		} else {
			test.log(LogStatus.FAIL, "The ModelorseriesString   is not match : " + Modelorseries.getText());
		}
		logger.info("The ModelorseriesString  is : " + Modelorseries.getText());
		softassert.assertAll();
	}

	@Test(priority = 149, groups = { "StringVerification", "UI" })
	public void verifyExprortbutton2Stringisdisplayed() throws Exception {
		setTestDesc("VerifyExprortbuttonStringisdisplayed");
		softassert = new SoftAssert();
		UIControl Exprortbutton = modeloptionPage.getExportbutton3();
		softassert.assertEquals(Exprortbutton.getText(), getLocalizedMessage("Exprortbutton2"));
		if (Exprortbutton.getText().equals(getLocalizedMessage("Exprortbutton2"))) {
			test.log(LogStatus.PASS, "The ExprortbuttonString is match : " + Exprortbutton.getText());
		} else {
			test.log(LogStatus.FAIL, "The ExprortbuttonString   is not match : " + Exprortbutton.getText());
		}
		logger.info("The ExprortbuttonString  is : " + Exprortbutton.getText());
		softassert.assertAll();
	}

	@Test(priority = 150, groups = { "StringVerification", "UI" })
	public void verifyCancelbutton5Stringisdisplayed() throws Exception {
		setTestDesc("VerifyCancelbutton4Stringisdisplayed");
		softassert = new SoftAssert();
		UIControl Cancelbutton4 = modeloptionPage.getCancelbutton4();
		softassert.assertEquals(Cancelbutton4.getText(), getLocalizedMessage("Cancelbutton4"));
		if (Cancelbutton4.getText().equals(getLocalizedMessage("Cancelbutton3"))) {
			test.log(LogStatus.PASS, "The CancelbuttonString is match : " + Cancelbutton4.getText());
		} else {
			test.log(LogStatus.FAIL, "The CancelbuttonString   is not match : " + Cancelbutton4.getText());
		}
		logger.info("The CancelbuttonString  is : " + Cancelbutton4.getText());
		softassert.assertAll();
		modeloptionPage.getCancelbutton4().click();
	}


}
