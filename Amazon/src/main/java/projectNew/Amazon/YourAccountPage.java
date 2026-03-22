package projectNew.Amazon;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YourAccountPage 
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	@FindBy(xpath="(//div[@class='a-column a-span9 a-span-last'])[2]")
	private WebElement loginAndSecurity;
	
	@FindBy(xpath="(//a[text()='Edit'])[1]")
	private WebElement editName;
	
	@FindBy(name="customerName")
	private WebElement newName;
	
	public void clickOnLoginAndSecurity()
	{
		wait.until(ExpectedConditions.elementToBeClickable(loginAndSecurity));
		loginAndSecurity.click();
	}
	
	public void clickOnEdit()
	{
		wait.until(ExpectedConditions.elementToBeClickable(editName));
		editName.click();
	}
	
	public void enterNewName()
	{
		wait.until(ExpectedConditions.visibilityOf(newName));
		newName.sendKeys("Abhijit");
	}
	
	public YourAccountPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

}
