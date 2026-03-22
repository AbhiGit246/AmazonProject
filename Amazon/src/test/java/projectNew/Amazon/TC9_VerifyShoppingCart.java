package projectNew.Amazon;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TC9_VerifyShoppingCart extends BaseClass
{
	// 9. Verify that items can be added to the shopping cart from product pages
	@Test(retryAnalyzer=RetryLogic.class)
	public void verifyingProdsAddedInCart()
	{
		HomePage homePage=new HomePage(driver);
		homePage.searchingProduct();
		
		ProductPage prodPage=new ProductPage(driver);
		prodPage.clickOnAddToCart();
	//	prodPage.clickOnCancelBtn();
		prodPage.clickOnNextAddToCartBtn();
		prodPage.clickOnGoToCart();
		
		
    }
		
	}


