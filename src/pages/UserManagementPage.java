package pages;

import java.util.List;

import org.openqa.selenium.remote.RemoteWebDriver;

import cocoro.lib.uiauto.UIControl;
import cocoro.pages.BasePage;

public class UserManagementPage extends BasePage {

	public UserManagementPage(RemoteWebDriver driver) throws Exception {
		super(driver);	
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

	public UIControl getProductkeyMenu() throws Exception {
		waitForControlToDisplay("getProductkeyMenu");
		return this.uiControl("getProductkeyMenu");
	}

	public UIControl getProductModelAndOptionMenu() throws Exception {
		waitForControlToDisplay("getProductModelAndOptionMenu");
		return this.uiControl("getProductModelAndOptionMenu");
	}

	public UIControl getSystemMenu() throws Exception {
		waitForControlToDisplay("getSystemMenu");
		return this.uiControl("getSystemMenu");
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

	public UIControl getAdministratorTab() throws Exception {
		waitForControlToDisplay("administratorTab");
		return this.uiControl("administratorTab");
	}

	public UIControl getUserTab() throws Exception {
		waitForControlToDisplay("userTab");
		return this.uiControl("userTab");
	}

	public UIControl getAdministratorID() throws Exception {
		waitForControlToDisplay("AdministratorIDstring");
		return this.uiControl("AdministratorIDstring");
	}

	public UIControl getName() throws Exception {
		waitForControlToDisplay("name");
		return this.uiControl("name");
	}

	public UIControl getNameFromUsertabHeader() throws Exception {
		waitForControlToDisplay("NameFromUsertabHeader");
		return this.uiControl("NameFromUsertabHeader");
	}

	public UIControl getemailAddress() throws Exception {
		waitForControlToDisplay("emailAddress");
		return this.uiControl("emailAddress");
	}

	public UIControl getEmailAddressFrmUserTab() throws Exception {
		waitForControlToDisplay("emailAddressFrmUserTab");
		return this.uiControl("emailAddressFrmUserTab");
	}

	public UIControl getRegion() throws Exception {
		waitForControlToDisplay("region");
		return this.uiControl("region");
	}

	public UIControl getUserTypeFrmUserTab() throws Exception {
		waitForControlToDisplay("UserTypeFrmUserTab");
		return this.uiControl("UserTypeFrmUserTab");
	}

	public UIControl Newadministratorregistrationstring() throws Exception {
		waitForControlToDisplay("Newadministratorregistrationstring");
		return this.uiControl("Newadministratorregistrationstring");
	}

	public UIControl newadministratorstring() throws Exception {
		waitForControlToDisplay("newadministratorstring");
		return this.uiControl("newadministratorstring");
	}

	public UIControl AdministratorIDStringFrmCreateNew() throws Exception {
		waitForControlToDisplay("AdministratorIDStringFrmCreateNew");
		return this.uiControl("AdministratorIDStringFrmCreateNew");
	}

	public UIControl Administratornamestring1() throws Exception {
		waitForControlToDisplay("Administratornamestring1");
		return this.uiControl("Administratornamestring1");
	}

	public UIControl emailaddressstring1() throws Exception {
		waitForControlToDisplay("emailaddressstring1");
		return this.uiControl("emailaddressstring1");
	}

	public UIControl Retypestring() throws Exception {
		waitForControlToDisplay("Retypestring");
		return this.uiControl("Retypestring");
	}

	public UIControl regionstring1() throws Exception {
		waitForControlToDisplay("regionstring1");
		return this.uiControl("regionstring1");
	}

	public UIControl Lockcontrolstring() throws Exception {
		waitForControlToDisplay("Lockcontrolstring");
		return this.uiControl("Lockcontrolstring");
	}

	public UIControl administrationpermissionsstring() throws Exception {
		waitForControlToDisplay("administrationpermissionsstring");
		return this.uiControl("administrationpermissionsstring");
	}

	public UIControl privilegedadministrationstring() throws Exception {
		waitForControlToDisplay("privilegedadministrationstring");
		return this.uiControl("privilegedadministrationstring");
	}

	public UIControl setadministratorprivilegesstring() throws Exception {
		waitForControlToDisplay("setadministratorprivilegesstring");
		return this.uiControl("setadministratorprivilegesstring");
	}

	public UIControl deletingproductkeystring() throws Exception {
		waitForControlToDisplay("deletingproductkeystring");
		return this.uiControl("deletingproductkeystring");
	}

	public UIControl Dealeraccountstring() throws Exception {
		waitForControlToDisplay("Dealeraccountstring");
		return this.uiControl("Dealeraccountstring");
	}

	public UIControl specialusersstring() throws Exception {
		waitForControlToDisplay("specialusersstring");
		return this.uiControl("specialusersstring");
	}

	public UIControl SystemDataUserstring() throws Exception {
		waitForControlToDisplay("SystemDataUserstring");
		return this.uiControl("SystemDataUserstring");
	}

	public UIControl UnlockUserstring() throws Exception {
		waitForControlToDisplay("UnlockUserstring");
		return this.uiControl("UnlockUserstring");
	}

	public UIControl SpeedCTOUserstring() throws Exception {
		waitForControlToDisplay("SpeedCTOUserstring");
		return this.uiControl("SpeedCTOUserstring");
	}

	public UIControl PasswordResetUserstring() throws Exception {
		waitForControlToDisplay("PasswordResetUserstring");
		return this.uiControl("PasswordResetUserstring");
	}

	public UIControl getAction() throws Exception {
		waitForControlToDisplay("Action");
		return this.uiControl("Action");
	}

	public UIControl getActionFrmUserTab() throws Exception {
		waitForControlToDisplay("ActionFrmUserTab");
		return this.uiControl("ActionFrmUserTab");
	}

	public UIControl getCreatebutton() throws Exception {
		waitForControlToDisplay("Createbutton");
		return this.uiControl("Createbutton");
	}

	public UIControl createButtonFrmUserTab() throws Exception {
		waitForControlToDisplay("CreatebuttonFrmUserTab");
		return this.uiControl("CreatebuttonFrmUserTab");
	}

	public UIControl getCreateNewbutton() throws Exception {
		waitForControlToDisplay("CreateNewbutton");
		return this.uiControl("CreateNewbutton");
	}

	public UIControl getCreateNewbuttonFrmUserTab() throws Exception {
		waitForControlToDisplay("CreateNewbuttonFrmUserTab");
		return this.uiControl("CreateNewbuttonFrmUserTab");
	}

	public UIControl getCancelButton() throws Exception {
		waitForControlToDisplay("CancelButton");
		return this.uiControl("CancelButton");
	}

	public UIControl getCancelButtonFrmUserTab() throws Exception {
		waitForControlToDisplay("CancelButtonFrmUserTab");
		return this.uiControl("CancelButtonFrmUserTab");
	}

	public UIControl Newuserregistrationstring() throws Exception {
		waitForControlToDisplay("Newuserregistrationstring");
		return this.uiControl("Newuserregistrationstring");
	}

	public UIControl newuseryouwanttocreatestring() throws Exception {
		waitForControlToDisplay("newuseryouwanttocreatestring");
		return this.uiControl("newuseryouwanttocreatestring");
	}

	public UIControl Usertypestring() throws Exception {
		waitForControlToDisplay("Usertypestring");
		return this.uiControl("Usertypestring");
	}

	public UIControl registerandfillstring() throws Exception {
		waitForControlToDisplay("registerandfillstring");
		return this.uiControl("registerandfillstring");
	}

	public UIControl UseIDstring() throws Exception {
		waitForControlToDisplay("UseIDstring");
		return this.uiControl("UseIDstring");
	}

	public UIControl getUserNameString() throws Exception {
		waitForControlToDisplay("UserNameString");
		return this.uiControl("UserNameString");
	}

	public UIControl getPasswordString() throws Exception {
		waitForControlToDisplay("passwordString");
		return this.uiControl("passwordString");
	}

	public UIControl getReEnterPasswordString() throws Exception {
		waitForControlToDisplay("ReEnterPasswordString");
		return this.uiControl("ReEnterPasswordString");
	}

	public UIControl getLockControlStringFrmUsertab() throws Exception {
		waitForControlToDisplay("LockControlStringFrmUsertab");
		return this.uiControl("LockControlStringFrmUsertab");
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

	public UIControl getUserID() throws Exception {
		waitForControlToDisplay("UserIDFrmUserTab");
		return this.uiControl("UserIDFrmUserTab");
	}

	public UIControl getProductKey() throws Exception {
		waitForControlToDisplay("ProductKey");
		return this.uiControl("ProductKey");
	}

	public UIControl ViewDeleteString() throws Exception {
		waitForControlToDisplay("ViewDeleteString");
		return this.uiControl("ViewDeleteString");
	}

	public UIControl SystemString() throws Exception {
		waitForControlToDisplay("SystemString");
		return this.uiControl("SystemString");
	}

	public UIControl getStringRegNewUser() throws Exception {
		waitForControlToDisplay("StringRegNewUser");
		return this.uiControl("StringRegNewUser");
	}

}
