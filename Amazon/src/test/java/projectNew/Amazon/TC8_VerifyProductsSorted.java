package projectNew.Amazon;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TC8_VerifyProductsSorted extends BaseClass
{
	// 8. Check if products can be sorted by relevance, price, ratings, etc
	@Test(retryAnalyzer=RetryLogic.class)
	public void sorting()
	{
		HomePage homePage=new HomePage(driver);
		homePage.searchingProduct();
		
		ProductPage prodPage=new ProductPage(driver);
//		prodPage.selectSortByText("Price: Low to High");
//		Assert.assertTrue(prodPage.isSortedLowToHigh(), "price not sorted");
		
		prodPage.selectSortByText("Price: High to Low");
		Assert.assertTrue(prodPage.isSortedHighToLow(), "price not sorted");	
	}
}
