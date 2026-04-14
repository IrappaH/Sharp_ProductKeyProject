package pages;

import java.util.List;

import org.openqa.selenium.remote.RemoteWebDriver;

import cocoro.lib.uiauto.UIControl;
import cocoro.pages.BasePage;


public class UserManagement extends BasePage {

	public UserManagement(RemoteWebDriver driver) throws Exception {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	public UIControl getUsermangString()  throws Exception {
		waitForControlToDisplay("getUsermangString");
		return this.uiControl("getUsermangString");
	
	}

	
	public UIControl homePagelogoimg() throws Exception {
		waitForControlToDisplay("homePagelogoimg");
		return this.uiControl("homePagelogoimg");
	}
	
	public UIControl getHeaderBackgroundColor() throws Exception {
		waitForControlToDisplay("getHeaderBackgroundColor");
		return this.uiControl("getHeaderBackgroundColor");
	}
	public UIControl getDefaultUsermangString() throws Exception {
		waitForControlToDisplay("defaultSelectedUsermngmentString");
		return this.uiControl("defaultSelectedUsermngmentString");
	}
	
	
	public UIControl getProductkeyMenu()  throws Exception {
		waitForControlToDisplay("getProductkeyMenu");
		return this.uiControl("getProductkeyMenu");
	}
	
	public UIControl getProductModelAndOptionMenu()  throws Exception {
		waitForControlToDisplay("getProductModelAndOptionMenu");
		return this.uiControl("getProductModelAndOptionMenu");
	}
	
	public UIControl getSystemMenu()  throws Exception {
		waitForControlToDisplay("getSystemMenu");
		return this.uiControl("getSystemMenu");
	}
	public UIControl getMyAccountBtn() throws Exception {
		waitForControlToDisplay("getMyAccountBtn");
		return this.uiControl("getMyAccountBtn");
	}
	
	public UIControl getLogoutBtn() throws Exception {
		waitForControlToDisplay("getLogoutBtn");
		return this.uiControl("getLogoutBtn");
	}
	
	public String getHomePageTitle() throws Exception {
		waitForControlToDisplay("homePagetitle");
		return this.uiControl("homePagetitle").getText();
	}

	public UIControl getUserLbl() throws Exception {
		return this.uiControl("userLbl");
	}
	
	public UIControl serviceIcon() throws Exception {
		return this.uiControl("serviceIcon");
	}
	public UIControl getHomeColor() throws Exception {
		return this.uiControl("getHomeColor");
	}

	public UIControl logoutBtn() throws Exception {
		waitForControlToDisplay("logoutBtn");
		return this.uiControl("logoutBtn");
	}


	public UIControl getadministratorTab() throws Exception {
		waitForControlToDisplay("administratorTab");
		return this.uiControl("administratorTab");
	}


	public UIControl getuserTab() throws Exception {
		waitForControlToDisplay("userTab");
		return this.uiControl("userTab");
	}


	public UIControl getAdministratorID()throws Exception {
		waitForControlToDisplay("AdministratorID");
		return this.uiControl("AdministratorID");
	}

	public UIControl getName()throws Exception {
		waitForControlToDisplay("name");
		return this.uiControl("name");
	}
	public UIControl getName1()throws Exception {
		waitForControlToDisplay("name1");
		return this.uiControl("name1");
	}
	
	public UIControl getemailAddress()throws Exception {
		waitForControlToDisplay("emailAddress");
		return this.uiControl("emailAddress");
	}
	public UIControl getemailAddress1()throws Exception {
		waitForControlToDisplay("emailAddress1");
		return this.uiControl("emailAddress1");
	}

	public UIControl getRegion()throws Exception {
		waitForControlToDisplay("region");
		return this.uiControl("region");
	}
	public UIControl getUserType()throws Exception {
		waitForControlToDisplay("UserType");
		return this.uiControl("UserType");
	}
	
	public UIControl Newadministratorregistrationstring()throws Exception {
		waitForControlToDisplay("Newadministratorregistrationstring");
		return this.uiControl("Newadministratorregistrationstring");
	}
	public UIControl newadministratorstring()throws Exception {
		waitForControlToDisplay("newadministratorstring");
		return this.uiControl("newadministratorstring");
	}
	public UIControl AdministratorIDstring()throws Exception {
		waitForControlToDisplay("AdministratorIDstring");
		return this.uiControl("AdministratorIDstring");
	}
	
	public UIControl Administratornamestring1()throws Exception {
		waitForControlToDisplay("Administratornamestring1");
		return this.uiControl("Administratornamestring1");
	}
	
	public UIControl emailaddressstring1()throws Exception {
		waitForControlToDisplay("emailaddressstring1");
		return this.uiControl("emailaddressstring1");
	}
	public UIControl Retypestring()throws Exception {
		waitForControlToDisplay("Retypestring");
		return this.uiControl("Retypestring");
	}
	public UIControl regionstring1()throws Exception {
		waitForControlToDisplay("regionstring1");
		return this.uiControl("regionstring1");
	}
	public UIControl Lockcontrolstring()throws Exception {
		waitForControlToDisplay("Lockcontrolstring");
		return this.uiControl("Lockcontrolstring");
	}
	public UIControl administrationpermissionsstring()throws Exception {
		waitForControlToDisplay("administrationpermissionsstring");
		return this.uiControl("administrationpermissionsstring");
	}
	public UIControl privilegedadministrationstring()throws Exception {
		waitForControlToDisplay("privilegedadministrationstring");
		return this.uiControl("privilegedadministrationstring");
	}
	public UIControl setadministratorprivilegesstring()throws Exception {
		waitForControlToDisplay("setadministratorprivilegesstring");
		return this.uiControl("setadministratorprivilegesstring");
	}
	public UIControl deletingproductkeystring()throws Exception {
		waitForControlToDisplay("deletingproductkeystring");
		return this.uiControl("deletingproductkeystring");
	}
	public UIControl Dealeraccountstring()throws Exception {
		waitForControlToDisplay("Dealeraccountstring");
		return this.uiControl("Dealeraccountstring");
	}
	public UIControl specialusersstring()throws Exception {
		waitForControlToDisplay("specialusersstring");
		return this.uiControl("specialusersstring");
	}
	public UIControl SystemDataUserstring()throws Exception {
		waitForControlToDisplay("SystemDataUserstring");
		return this.uiControl("SystemDataUserstring");
	}
	public UIControl UnlockUserstring()throws Exception {
		waitForControlToDisplay("UnlockUserstring");
		return this.uiControl("UnlockUserstring");
	}
	public UIControl SpeedCTOUserstring()throws Exception {
		waitForControlToDisplay("SpeedCTOUserstring");
		return this.uiControl("SpeedCTOUserstring");
	}
	public UIControl PasswordResetUserstring()throws Exception {
		waitForControlToDisplay("PasswordResetUserstring");
		return this.uiControl("PasswordResetUserstring");
	}
	public UIControl getAction()throws Exception {
		waitForControlToDisplay("Action");
		return this.uiControl("Action");
	}
	public UIControl getAction1()throws Exception {
		waitForControlToDisplay("Action1");
		return this.uiControl("Action1");
	}


	public UIControl getCreatebutton()throws Exception {
		waitForControlToDisplay("Createbutton");
		return this.uiControl("Createbutton");
	}
	public UIControl getCreatebutton1()throws Exception {
		waitForControlToDisplay("Createbutton1");
		return this.uiControl("Createbutton1");
	}


	public UIControl getCreateNewbutton()throws Exception {
		waitForControlToDisplay("CreateNewbutton");
		return this.uiControl("CreateNewbutton");
	}
	public UIControl getCreateNewbutton1()throws Exception {
		waitForControlToDisplay("CreateNewbutton1");
		return this.uiControl("CreateNewbutton1");
	}


	public UIControl getCancelButton()throws Exception {
		waitForControlToDisplay("CancelButton");
		return this.uiControl("CancelButton");
	}
	public UIControl getCancelButton1()throws Exception {
		waitForControlToDisplay("CancelButton1");
		return this.uiControl("CancelButton1");
	}
	public UIControl Newuserregistrationstring()throws Exception {
		waitForControlToDisplay("Newuserregistrationstring");
		return this.uiControl("Newuserregistrationstring");
	}
	public UIControl newuseryouwanttocreatestring()throws Exception {
		waitForControlToDisplay("newuseryouwanttocreatestring");
		return this.uiControl("newuseryouwanttocreatestring");
	}
	public UIControl Usertypestring()throws Exception {
		waitForControlToDisplay("Usertypestring");
		return this.uiControl("Usertypestring");
	}
	public UIControl registerandfillstring()throws Exception {
		waitForControlToDisplay("registerandfillstring");
		return this.uiControl("registerandfillstring");
	}
	public UIControl UseIDstring()throws Exception {
		waitForControlToDisplay("UseIDstring");
		return this.uiControl("UseIDstring");
	}
	public UIControl Usernamestring()throws Exception {
		waitForControlToDisplay("Usernamestring");
		return this.uiControl("Usernamestring");
	}
	public UIControl passwordstring()throws Exception {
		waitForControlToDisplay("passwordstring");
		return this.uiControl("passwordstring");
	}
	public UIControl Reenterpasswordstring()throws Exception {
		waitForControlToDisplay("Reenterpasswordstring");
		return this.uiControl("Reenterpasswordstring");
	}
	public UIControl Lockcontrol1string()throws Exception {
		waitForControlToDisplay("Lockcontrol1string");
		return this.uiControl("Lockcontrol1string");
	}


	public UIControl getActiondropdown() throws Exception {
		waitForControlToDisplay("Actiondropdown");
		return this.uiControl("Actiondropdown");
	}


	public UIControl getDropDown() throws Exception {
		waitForControlToDisplay("DropDown");
		return this.uiControl("DropDown");
		
	}


	public UIControl AdminPrivillageClosseString() throws Exception {
		waitForControlToDisplay("AdminPrivillagecloseString");
		return this.uiControl("AdminPrivillagecloseString");
		
	}


	public UIControl updatebtnString() throws Exception {
		waitForControlToDisplay("updatebtnString");
		return this.uiControl("updatebtnString");
	}


	public UIControl logDisplaypage() throws Exception {
		waitForControlToDisplay("logDisplayClosseString");
		return this.uiControl("logDisplayClosseString");
	}
	public UIControl getUserID()throws Exception {
		waitForControlToDisplay("UserID");
		return this.uiControl("UserID");
	}

	public UIControl getProductKey()throws Exception {
		waitForControlToDisplay("ProductKey");
		return this.uiControl("ProductKey");
	}
	
	public UIControl ViewDeleteString() throws Exception {
		waitForControlToDisplay("ViewDeleteString");
		return this.uiControl("ViewDeleteString");
	}
	public UIControl BulkissuingofproductkeysString() throws Exception {
		waitForControlToDisplay("BulkissuingofproductkeysString");
		return this.uiControl("BulkissuingofproductkeysString");
	}
	public UIControl allthefieldsString1() throws Exception {
		waitForControlToDisplay("allthefieldsString1");
		return this.uiControl("allthefieldsString1");
	}
	public UIControl MFPmodelID() throws Exception {
		waitForControlToDisplay("MFPmodelID");
		return this.uiControl("MFPmodelID");
	}
	public UIControl MFPserialnumber() throws Exception {
		waitForControlToDisplay("MFPserialnumber");
		return this.uiControl("MFPserialnumber");
	}
	public UIControl MFPOptionID() throws Exception {
		waitForControlToDisplay("MFPOptionID");
		return this.uiControl("MFPOptionID");
	}
	public UIControl ApplicationNumber() throws Exception {
		waitForControlToDisplay("ApplicationNumber");
		return this.uiControl("ApplicationNumber");
	}
	public UIControl search() throws Exception {
		waitForControlToDisplay("search");
		return this.uiControl("search");
	}
	public UIControl reset() throws Exception {
		waitForControlToDisplay("reset");
		return this.uiControl("reset");
	}
	public UIControl BulkissuingofproductkeysString1() throws Exception {
		waitForControlToDisplay("BulkissuingofproductkeysString1");
		return this.uiControl("BulkissuingofproductkeysString1");
	}
	public UIControl ImportString() throws Exception {
		waitForControlToDisplay("ImportString");
		return this.uiControl("ImportString");
	}
	public UIControl SystemString() throws Exception {
		waitForControlToDisplay("SystemString");
		return this.uiControl("SystemString");
	}
	public UIControl getLogDisplayString() throws Exception {
		waitForControlToDisplay("LogDisplayString");
		return this.uiControl("LogDisplayString");
	}
	public UIControl getallthefieldsString() throws Exception {
		waitForControlToDisplay("allthefieldsString");
		return this.uiControl("allthefieldsString");
	}
	public UIControl getregionString() throws Exception {
		waitForControlToDisplay("regionString");
		return this.uiControl("regionString");
	}
	public UIControl getStartdateandtimeString() throws Exception {
		waitForControlToDisplay("StartdateandtimeString");
		return this.uiControl("StartdateandtimeString");
	}
	public UIControl getEnddateandtimeString() throws Exception {
		waitForControlToDisplay("EnddateandtimeString");
		return this.uiControl("EnddateandtimeString");
	}
	public UIControl getReportbuttonString() throws Exception {
		waitForControlToDisplay("ReportbuttonString");
		return this.uiControl("ReportbuttonString");
	}
	public UIControl getAdminEmailString() throws Exception {
		waitForControlToDisplay("AdminEmailString");
		return this.uiControl("AdminEmailString");
	}
	public UIControl getEmailallthefieldsString() throws Exception {
		waitForControlToDisplay("EmailallthefieldsString");
		return this.uiControl("EmailallthefieldsString");
	}
	public UIControl getAdministratornameString() throws Exception {
		waitForControlToDisplay("AdministratornameString");
		return this.uiControl("AdministratornameString");
	}
	public UIControl getemailaddressString() throws Exception {
		waitForControlToDisplay("emailaddressString");
		return this.uiControl("emailaddressString");
	}
	public UIControl getCcemailaddressString() throws Exception {
		waitForControlToDisplay("CcemailaddressString");
		return this.uiControl("CcemailaddressString");
	}
	public UIControl getBccemailaddressString() throws Exception {
		waitForControlToDisplay("BccemailaddressString");
		return this.uiControl("BccemailaddressString");
	}
	public UIControl getUpdateString() throws Exception {
		waitForControlToDisplay("UpdateString");
		return this.uiControl("UpdateString");
	}
	public UIControl getsettingString() throws Exception {
		waitForControlToDisplay("settingString");
		return this.uiControl("settingString");
	}
	public UIControl getsettingallthefieldsString() throws Exception {
		waitForControlToDisplay("settingallthefieldsString");
		return this.uiControl("settingallthefieldsString");
	}
	public UIControl getMaximumpasswordattemptsString() throws Exception {
		waitForControlToDisplay("MaximumpasswordattemptsString");
		return this.uiControl("MaximumpasswordattemptsString");
	}
	public UIControl getNextFeatureIDString() throws Exception {
		waitForControlToDisplay("NextFeatureIDString");
		return this.uiControl("NextFeatureIDString");
	}
	public UIControl getBulkdeleteundeliveredkeysString() throws Exception {
		waitForControlToDisplay("BulkdeleteundeliveredkeysString");
		return this.uiControl("BulkdeleteundeliveredkeysString");
	}
	public UIControl getUpdateString1() throws Exception {
		waitForControlToDisplay("UpdateString1");
		return this.uiControl("UpdateString1");
	}
	public UIControl getserviceString() throws Exception {
		waitForControlToDisplay("serviceString");
		return this.uiControl("serviceString");
	}
	public UIControl getCurrentservicestatusString() throws Exception {
		waitForControlToDisplay("CurrentservicestatusString");
		return this.uiControl("CurrentservicestatusString");
	}
	public UIControl getUpdateString2() throws Exception {
		waitForControlToDisplay("UpdateString2");
		return this.uiControl("UpdateString2");
	}
	public UIControl getKeyManagementString() throws Exception {
		waitForControlToDisplay("KeyManagementString");
		return this.uiControl("KeyManagementString");
	}
	public UIControl getsystemMFPModelIDString() throws Exception {
		waitForControlToDisplay("systemMFPModelIDString");
		return this.uiControl("systemMFPModelIDString");
	}

	public UIControl getsystemMFPserialnumberString() throws Exception {
		waitForControlToDisplay("systemMFPserialnumberString");
		return this.uiControl("systemMFPserialnumberString");
	}

	public UIControl getsystemMFPOptionIDString() throws Exception {
		waitForControlToDisplay("systemMFPOptionIDString");
		return this.uiControl("systemMFPOptionIDString");
	}

	public UIControl getsystemApplicationNumberString() throws Exception {
		waitForControlToDisplay("systemApplicationNumberString");
		return this.uiControl("systemApplicationNumberString");
	}
	public UIControl getsystemSearchString() throws Exception {
		waitForControlToDisplay("systemSearchString");
		return this.uiControl("systemSearchString");
	}
	public UIControl getsystemResetString() throws Exception {
		waitForControlToDisplay("systemResetString");
		return this.uiControl("systemResetString");
	}
	public UIControl getMyAccountUserIDString() throws Exception {
		waitForControlToDisplay("MyAccountUserIDString");
		return this.uiControl("MyAccountUserIDString");
	}
	public UIControl getMyAccountString() throws Exception {
		waitForControlToDisplay("MyAccountString");
		return this.uiControl("MyAccountString");
	}
	public UIControl getMyAccountUsernameString() throws Exception {
		waitForControlToDisplay("MyAccountUsernameString");
		return this.uiControl("MyAccountUsernameString");
	}
	public UIControl getMyAccountemailaddressString() throws Exception {
		waitForControlToDisplay("MyAccountemailaddressString");
		return this.uiControl("MyAccountemailaddressString");
	}
	public UIControl getchangeyourpasswordString() throws Exception {
		waitForControlToDisplay("changeyourpasswordString");
		return this.uiControl("changeyourpasswordString");
	}
	public UIControl getCurrentPasswordString() throws Exception {
		waitForControlToDisplay("CurrentPasswordString");
		return this.uiControl("CurrentPasswordString");
	}
	public UIControl getNewpasswordString() throws Exception {
		waitForControlToDisplay("NewpasswordString");
		return this.uiControl("NewpasswordString");
	}
	public UIControl getReenternewpasswordString() throws Exception {
		waitForControlToDisplay("ReenternewpasswordString");
		return this.uiControl("ReenternewpasswordString");
	}
	public UIControl getchangeString() throws Exception {
		waitForControlToDisplay("changeString");
		return this.uiControl("changeString");
	}
	public UIControl getcancelString() throws Exception {
		waitForControlToDisplay("cancelString");
		return this.uiControl("cancelString");
	}




	
	






	
	
	
}

