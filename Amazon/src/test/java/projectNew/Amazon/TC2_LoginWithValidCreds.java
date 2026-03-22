
package projectNew.Amazon;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
@Listeners(ListenersLogic.class)

public class TC2_LoginWithValidCreds extends BaseClass
{
	// 2. Verify login is successful with correct email and password
	@Test()
	public void loginWithValidCreds()
	{
		HomePage homePage=new HomePage(driver);
		homePage.mouseHoverOverAccAndList(driver);
		homePage.clickOnStartHereBtn();
		
		LoginPage loginPage=new LoginPage(driver);
		loginPage.enterValidEmail();
		loginPage.clickOnContinueBtn();
		loginPage.enterValidPassword();
		loginPage.clickOnSignInBtn();
	}
}
