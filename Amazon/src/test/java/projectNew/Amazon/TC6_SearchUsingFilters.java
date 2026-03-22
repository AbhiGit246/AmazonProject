package projectNew.Amazon;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TC6_SearchUsingFilters extends BaseClass
{
	// 6. Verify that searching with filters (e.g. category, price range) yields accurate results
	@Test(retryAnalyzer=RetryLogic.class)
	public void searchWithFilters()
	{
		HomePage homePage=new HomePage(driver);
		homePage.searchingProduct();
		
		SearchPage searchPage=new SearchPage(driver);
		searchPage.searchByBrand();
		searchPage.searchByPriceRange();
		
	}
}
