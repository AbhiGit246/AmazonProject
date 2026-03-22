package projectNew.Amazon;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TC3_LoginFailsWithInvalidCreds extends BaseClass
{
	// 3. Ensure login fails with incorrect email or password
	@Test(retryAnalyzer=RetryLogic.class)
	public void verifyLoginWithInvalidCreds()
	{
		HomePage homePage=new HomePage(driver);
		homePage.mouseHoverOverAccAndList(driver);
		homePage.clickOnSignInBtn();
		
		LoginPage loginPage=new LoginPage(driver);
		loginPage.enterValidEmail();
		loginPage.clickOnContinueBtn();
		loginPage.enterInvalidPassword();
		loginPage.clickOnSignInBtn();
		loginPage.validationText();
		}
}
