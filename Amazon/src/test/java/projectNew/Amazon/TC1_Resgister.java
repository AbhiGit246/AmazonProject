package projectNew.Amazon;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TC1_Resgister extends BaseClass
{
	@Test(retryAnalyzer=RetryLogic.class)
	// 1. Test if a new user can successfully register
	public void registerToAmazon()
	{
		HomePage homePage=new HomePage(driver);
		homePage.mouseHoverOverAccAndList(driver);
		homePage.clickOnStartHereBtn();
		
		CreateAccountPage loginPage=new CreateAccountPage(driver);
		loginPage.enterValidUsername();
		loginPage.clickOnContinueBtn();
		loginPage.clickOnProceedToCreateAccBtn();
		loginPage.enterMobileNumber();
		loginPage.enterFullName();
		loginPage.enterPassword();
		loginPage.clickOnVerifyNumber();
	}
}
