package projectNew.Amazon;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage 
{
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	@FindBy(css = "h2.a-size-mini span")
	private WebElement productTitle;

	@FindBy(xpath = "//span[@class='a-price']")
	private WebElement price;

	@FindBy(xpath = "//i[@data-cy='reviews-ratings-slot']")
	private WebElement reviewsRating;

	@FindBy(id = "s-result-sort-select")
	private WebElement sortDropDown;

	@FindBy(xpath = "//li[@class='a-dropdown-item a-declarative']")
	List<WebElement> sortedList;
	
	@FindBy(xpath="(//button[text()='Add to cart'])[15]")
	private WebElement addToCart;
	
	@FindBy(xpath="//input[@class='a-button-input']")
	private WebElement cancelBtn;
	
	@FindBy(xpath="(//button[text()='Add to cart'])[71]")
	private WebElement nextAddToCartBtn;
	
	@FindBy(xpath="//strong[@text='Item Added']")
	private WebElement itemAdded;
	
	@FindBy(xpath ="//a[contains(text(),'Cart')]")
	private WebElement goToCart;
	
	public void clickOnAddToCart()
	{
		wait.until(ExpectedConditions.elementToBeClickable(addToCart));
		addToCart.click();
	}
	
	public void clickOnNextAddToCartBtn()
	{
		wait.until(ExpectedConditions.elementToBeClickable(nextAddToCartBtn));
		nextAddToCartBtn.click();
	}
	
	public void clickOnGoToCart()
	{
		wait.until(ExpectedConditions.invisibilityOf(itemAdded));
		wait.until(ExpectedConditions.elementToBeClickable(goToCart));
		goToCart.click();
	}
	
	public void clickOnCancelBtn()
	{
		wait.until(ExpectedConditions.elementToBeClickable(cancelBtn));
		cancelBtn.click();
	}
	
	public void selectSortByText(String text) 
	{
		wait.until(ExpectedConditions.visibilityOf(sortDropDown));
		Select select = new Select(sortDropDown);
		select.selectByVisibleText(text);
		wait.until(ExpectedConditions.visibilityOfAllElements(sortedList));
	}

	public List<Double> getProductPrices() 
	{
		List<Double> priceList = new ArrayList<>();
		for (WebElement price : sortedList) 
		{
			try 
			{
				priceList.add(Double.parseDouble(price.getText().replace(",", "")));
			} 
			catch (Exception e) 
				{
				continue;
				}
		}
		return priceList;
	}

	public boolean isSortedLowToHigh() 
	{
		List<Double> actual = getProductPrices();
		List<Double> sorted = new ArrayList<>(actual);
		Collections.sort(sorted);
		return actual.equals(sorted);
	}

	public boolean isSortedHighToLow() 
	{
		List<Double> actual = getProductPrices();
		List<Double> sorted = new ArrayList<>(actual);
		Collections.sort(sorted, Collections.reverseOrder());
		return actual.equals(sorted);
	}

	public boolean isTitleDisplayed() 
	{
		wait.until(ExpectedConditions.visibilityOf(productTitle));
		return productTitle.isDisplayed();
	}

	public boolean isPriceDisplayed() 
	{
		wait.until(ExpectedConditions.visibilityOf(price));
		return price.isDisplayed();
	}

	public boolean isReviewDisplayed() 
	{
		wait.until(ExpectedConditions.visibilityOf(reviewsRating));
		return reviewsRating.isDisplayed();
	}

	public ProductPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
