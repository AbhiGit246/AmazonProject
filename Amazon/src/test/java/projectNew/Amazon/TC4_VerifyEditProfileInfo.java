package projectNew.Amazon;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TC4_VerifyEditProfileInfo extends BaseClass
{
	//4. Check if a user can successfully edit their profile information
	@Test(retryAnalyzer=RetryLogic.class)
	public void editProfileInfo()
	{
		HomePage homePage=new HomePage(driver);
		homePage.mouseHoverOverAccAndList(driver);
		homePage.clickOnSignInBtn();
		LoginPage loginPage=new LoginPage(driver);
		loginPage.enterValidEmail();
		loginPage.clickOnContinueBtn();
		loginPage.enterValidPassword();
		loginPage.clickOnSignInBtn();
		homePage.mouseHoverOverAccAndList(driver);
		homePage.clickOnYourAccount();
		YourAccountPage yourAccount=new YourAccountPage(driver);
		yourAccount.clickOnLoginAndSecurity();
		yourAccount.clickOnEdit();
		yourAccount.enterNewName();
		
	}

}
