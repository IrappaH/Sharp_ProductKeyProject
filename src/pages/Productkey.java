package pages;

import java.util.List;

import org.openqa.selenium.remote.RemoteWebDriver;

import cocoro.lib.uiauto.UIControl;
import cocoro.pages.BasePage;


public class Productkey extends BasePage {

	public Productkey(RemoteWebDriver driver) throws Exception {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	public UIControl getProductkeyString()  throws Exception {
		waitForControlToDisplay("ProductkeyString");
		return this.uiControl("ProductkeyString");
	
	}
	public UIControl UsermangString1()  throws Exception {
		waitForControlToDisplay("UsermangString1");
		return this.uiControl("UsermangString1");
	
	}
	
	public UIControl ModelOptionsString1()  throws Exception {
		waitForControlToDisplay("ModelOptionsString1");
		return this.uiControl("ModelOptionsString1");
	}
	
	public UIControl systemString1()  throws Exception {
		waitForControlToDisplay("systemString1");
		return this.uiControl("systemString1");
	}
	public UIControl MyAccountString1() throws Exception {
		waitForControlToDisplay("MyAccountString1");
		return this.uiControl("MyAccountString1");
	}
	
	public UIControl LogoutString1() throws Exception {
		waitForControlToDisplay("LogoutString1");
		return this.uiControl("LogoutString1");
	}
	public UIControl ViewDeleteString() throws Exception {
		waitForControlToDisplay("ViewDeleteString");
		return this.uiControl("ViewDeleteString");
	}
	
}