package projectNew.Amazon;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TC11_CheckOut extends BaseClass 
{
	// 11. Validate the entire checkout processes, including address selection, payment method selection and order review

	@Test(retryAnalyzer=RetryLogic.class)
	public void checkOut()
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
		checkoutPage.clickOnChangeAddressBtn();
		checkoutPage.clickOnSelectAddress();
		checkoutPage.clickOnDeliverToThisAddressBtn();
		checkoutPage.clickOnUsePaymentMethodBtn();
	}
}
