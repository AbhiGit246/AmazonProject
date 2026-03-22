package projectNew.Amazon;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TC7_ValidateProductDetails extends BaseClass
{
	// 7. Ensure that the product detail page displays all necessary information(price, reviews, description)
	@Test(retryAnalyzer=RetryLogic.class)
	public void ensureProductDetail()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		HomePage homePage=new HomePage(driver);
		homePage.searchingProduct();
		
		ProductPage productPage=new ProductPage(driver);
		js.executeScript("window.scrollBy(0,300);");
		Assert.assertTrue(productPage.isTitleDisplayed());
		Assert.assertTrue(productPage.isPriceDisplayed());
		Assert.assertTrue(productPage.isReviewDisplayed());
	}
}
