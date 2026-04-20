package pages;

import org.openqa.selenium.remote.RemoteWebDriver;

import cocoro.lib.uiauto.UIControl;
import cocoro.pages.BasePage;

public class HomePage extends BasePage {

	public HomePage(RemoteWebDriver driver) throws Exception {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public UIControl getUsermanagementTab() throws Exception {
		waitForControlToDisplay("getUsermangString");
		return this.uiControl("getUsermangString");
	}

	public UIControl getProductKeyTab() throws Exception {
		waitForControlToDisplay("getProductkeyMenu");
		return this.uiControl("getProductkeyMenu");
	}
	
	public UIControl getModelAndOptionTab() throws Exception {
		waitForControlToDisplay("getProductModelAndOptionMenu");
		return this.uiControl("getProductModelAndOptionMenu");
	}
	
	public UIControl getSystemTab() throws Exception {
		waitForControlToDisplay("getSystemMenu");
		return this.uiControl("getSystemMenu");
	}
}
