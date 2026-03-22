package projectNew.Amazon;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class CreateAccountPage 
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	
	@FindBy(id="ap_email_login")
	private WebElement userName;
	
	@FindBy(xpath="//input[@type='submit']")
	private WebElement continueBtn;
	
	@FindBy(xpath="//input[@class='a-button-input']")
	private WebElement proceedToCreateAcc;
	
	@FindBy(name="email")
	private WebElement mobileNumber;
	
	@FindBy(xpath="//input[@name='customerName']")
	private WebElement fullName;
	
	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(css="input#continue")
	private WebElement verifyMobileNumber;
	
	public void enterValidUsername()
	{
		wait.until(ExpectedConditions.visibilityOf(userName));
		userName.sendKeys("roricob952@pazuric.com");
	}
	public void clickOnContinueBtn()
	{
		wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
		continueBtn.click();
	}
	public void clickOnProceedToCreateAccBtn()
	{
		wait.until(ExpectedConditions.elementToBeClickable(proceedToCreateAcc));
		proceedToCreateAcc.click();
	}
	public void enterMobileNumber()
	{
		wait.until(ExpectedConditions.visibilityOf(mobileNumber));
		mobileNumber.sendKeys("7428730894");
	}
	public void enterFullName()
	{
		wait.until(ExpectedConditions.visibilityOf(fullName));
		fullName.sendKeys("John Smith");
	}
	public void enterPassword()
	{
		wait.until(ExpectedConditions.visibilityOf(password));
		password.sendKeys("Amazon1103");
	}
	public void clickOnVerifyNumber()
	{
		wait.until(ExpectedConditions.elementToBeClickable(verifyMobileNumber));
		verifyMobileNumber.click();
	}
	public CreateAccountPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
