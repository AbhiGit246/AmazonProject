package projectNew.Amazon;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
@Listeners(ListenersLogic.class)
public class TC10_UpdateAndRemoveProductOnCart extends BaseClass
{
	// 10. Test updating item quantities and removing items from the cart

	@Test
	public void updateProdctAndRemoveItem()
	{
		HomePage homePage=new HomePage(driver);
		homePage.searchingProduct();
		
		ProductPage prodPage=new ProductPage(driver);
		prodPage.clickOnAddToCart();
		prodPage.clickOnNextAddToCartBtn();
		prodPage.clickOnGoToCart();
		
		ShoppingCartPage shoppingCartPage=new ShoppingCartPage(driver);
		shoppingCartPage.clickOnDeleteBtn();
	}

}
