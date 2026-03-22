package projectNew.Amazon;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TC5_SearchinProductWIthName extends BaseClass
{
	// 5. Test searching for products using its name like shoe
	@Test(retryAnalyzer=RetryLogic.class)
	public void testSearchProducts()
	{
		HomePage homePage=new HomePage(driver);
		homePage.mouseHoverOverAccAndList(driver);
		homePage.clickOnSignInBtn();
		LoginPage loginPage=new LoginPage(driver);
		loginPage.enterValidEmail();
		loginPage.clickOnContinueBtn();
		loginPage.enterValidPassword();
		loginPage.clickOnSignInBtn();
		homePage.searchingProduct();
		
		
	}

}
