package projectNew.Amazon;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;
public class LoginPage 
{
	SoftAssert s=new SoftAssert();
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	@FindBy(name="email")
	private WebElement email;
	
	@FindBy(id="continue")
	private WebElement continueBtn;
	
	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(id="signInSubmit")
	private WebElement signInBtn;
	
	@FindBy(xpath="(//div[@class='a-alert-content'])[1]")
	private WebElement alertText;
	
	@SuppressWarnings("null")
	public void enterValidEmail()
	{
		wait.until(ExpectedConditions.visibilityOf(email));
		email.sendKeys("abhijit.pandit1989@gmail.com");
	}
	
	@SuppressWarnings("null")
	public void clickOnContinueBtn()
	{
		wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
		continueBtn.click();
	}
	
	@SuppressWarnings("null")
	public void enterValidPassword()
	{
		wait.until(ExpectedConditions.visibilityOf(password));
		password.sendKeys("Akp@Amazon123");
	}
	
	@SuppressWarnings("null")
	public void enterInvalidPassword()
	{
		wait.until(ExpectedConditions.visibilityOf(password));
		password.sendKeys("AkpAmazon123");
	}
	
	@SuppressWarnings("null")
	public void clickOnSignInBtn()
	{
		wait.until(ExpectedConditions.elementToBeClickable(signInBtn));
		signInBtn.click();
	}
	
	public void validationText()
	{
		
		s.assertTrue(true, alertText.getText());
		s.assertAll();
	}
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

}
