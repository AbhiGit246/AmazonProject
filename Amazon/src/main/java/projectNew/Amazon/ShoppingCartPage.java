package projectNew.Amazon;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShoppingCartPage 
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	
	@FindBy(xpath="//input[@value='Delete']")
	private WebElement deleteBtn;
	
	@FindBy(name="proceedToRetailCheckout")
	private WebElement proceedToBuyBtn;
	
	public void clickOnDeleteBtn()
	{
		wait.until(ExpectedConditions.elementToBeClickable(deleteBtn));
		deleteBtn.click();
	}
	
	public void clickOnProceedToBtn()
	{
		wait.until(ExpectedConditions.elementToBeClickable(proceedToBuyBtn));
		proceedToBuyBtn.click();
	}
	
	public ShoppingCartPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
