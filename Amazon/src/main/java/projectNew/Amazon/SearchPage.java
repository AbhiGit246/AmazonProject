package projectNew.Amazon;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage 
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	@FindBy(xpath="(//input[@type='checkbox']/following-sibling::i)[3]")
	private WebElement brands;
	
	@FindBy(xpath="(//span[@class='a-list-item']/a/span)[48]")
	private WebElement priceRange;
	
	public void searchByBrand()
	{
		wait.until(ExpectedConditions.elementToBeClickable(brands));
		brands.click();
	}
	public void searchByPriceRange()
	{
		wait.until(ExpectedConditions.elementToBeClickable(priceRange));
		priceRange.click();
	}
	
	public SearchPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

}
