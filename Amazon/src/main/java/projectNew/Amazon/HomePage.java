package projectNew.Amazon;
import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class HomePage 
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	// step1
		@FindBy(xpath="//div[@class='nav-line-1-container']/span")
		private WebElement accountAndList;
		
		@FindBy(xpath="//span[text()='Sign in']")
		private WebElement signInBtn;
		
		@FindBy(xpath="//span[text()='Your Account']")
		private WebElement yourAccount;
		
		@FindBy(xpath="//div[@id='nav-flyout-ya-signin']/div/a")
		private WebElement startHereBtn;
		
		@FindBy(id="twotabsearchtextbox")
		private WebElement searchProduct;
		
		@FindBy(xpath="//span[text()='Your Orders']")
		private WebElement yourOrders;
		
	
		
		// step2
		public void mouseHoverOverAccAndList(WebDriver driver)
		{
			Actions a=new Actions(driver);
			wait.until(ExpectedConditions.visibilityOf(accountAndList));
			a.moveToElement(accountAndList).perform();;
		}
		public void clickOnSignInBtn()
		{
			wait.until(ExpectedConditions.elementToBeClickable(signInBtn));
			signInBtn.click();
		}
		
		public void clickOnYourAccount()
		{
			wait.until(ExpectedConditions.elementToBeClickable(yourAccount));
			yourAccount.click();
		}
		
		public void clickOnStartHereBtn()
		{
			wait.until(ExpectedConditions.elementToBeClickable(startHereBtn));
			startHereBtn.click();
		}
		
		public void searchingProduct()
		{
			wait.until(ExpectedConditions.visibilityOf(searchProduct));
			searchProduct.sendKeys("shoe" + Keys.ENTER);
		}
		
		public void clickOnYourOrders()
		{
			wait.until(ExpectedConditions.elementToBeClickable(yourOrders));
			yourOrders.click();
		}
		
		
		
		// step3
		public HomePage(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
}
