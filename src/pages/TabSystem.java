package pages;

import java.util.List;

import org.openqa.selenium.remote.RemoteWebDriver;

import cocoro.lib.uiauto.UIControl;
import cocoro.pages.BasePage;


public class TabSystem extends BasePage {

	public TabSystem(RemoteWebDriver driver) throws Exception {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	public UIControl getProductkeyString()  throws Exception {
		waitForControlToDisplay("ProductkeyString");
		return this.uiControl("ProductkeyString");
	
	}
}