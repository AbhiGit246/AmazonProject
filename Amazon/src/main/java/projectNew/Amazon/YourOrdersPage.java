package projectNew.Amazon;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YourOrdersPage
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	
	@FindBy(xpath="//a[@id='a-autoid-6-announce']")
	private WebElement writeAProductReview;
	
	@FindBy(xpath="//img[contains(@alt,'star.')]")
	private List<WebElement> rateTheProduct;
	
	public void clickOnWriteProductReview()
	{
		wait.until(ExpectedConditions.elementToBeClickable(writeAProductReview));
		writeAProductReview.click();
	}
	
	public void clickOnProductReview(int starCount)
	{
		if(starCount <= rateTheProduct.size()) {
			rateTheProduct.get(starCount-1).click();
        }
	}
	
	
	public YourOrdersPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	

}
