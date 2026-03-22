package projectNew.Amazon;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
@Listeners(ListenersLogic.class)
public class TC14_RatingOnLastPurchaseOrder extends BaseClass
{
	// 14. Go to orders page and click on your last ordered product and give 5 star ratings
	@Test
	public void ratingsOnLastPurchase()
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
		homePage.clickOnYourOrders();
		
		YourOrdersPage yourOrdersPage=new YourOrdersPage(driver);
		yourOrdersPage.clickOnWriteProductReview();
		yourOrdersPage.clickOnProductReview(5);
	}

}
