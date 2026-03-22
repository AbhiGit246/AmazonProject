package projectNew.Amazon;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
@Listeners(ListenersLogic.class)
public class TC12_SelectPayment extends BaseClass
{
	// 12. Check if user is able to select each payment method
	
	@Test
	public void selectPayment()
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
		
		CheckoutPage checkOutPage=new CheckoutPage(driver);
		checkOutPage.selectEachPaymentMethods();
	}

}
