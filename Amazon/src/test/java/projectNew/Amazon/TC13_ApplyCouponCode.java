package projectNew.Amazon;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
@Listeners(ListenersLogic.class)
public class TC13_ApplyCouponCode extends BaseClass
{
	@Test
	public void applyCoupon()
	{
		HomePage homePage=new HomePage(driver);
		homePage.searchingProduct();
		
		ProductPage prodPage=new ProductPage(driver);
		prodPage.clickOnAddToCart();
		prodPage.clickOnNextAddToCartBtn();
		prodPage.clickOnGoToCart();
		
		ShoppingCartPage shoppingCart=new ShoppingCartPage(driver);
		shoppingCart.clickOnProceedToBtn();
		
		LoginPage loginPage=new LoginPage(driver);
		loginPage.enterValidEmail();
		loginPage.clickOnContinueBtn();
		loginPage.enterValidPassword();
		loginPage.clickOnSignInBtn();
		
		CheckoutPage checkoutPage=new CheckoutPage(driver);
		checkoutPage.enterCouponCode();
		checkoutPage.clickOnApplyCode();
	}

}
