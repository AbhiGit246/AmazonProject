package projectNew.Amazon;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage 
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	
	@FindBy(linkText="Change")
	private WebElement changeAddressBtn;
	
	
	
	@FindBy(xpath="(//div[@class='a-radio a-radio-fancy']/label/i)[4]")
	private WebElement selectAddress;
	
	@FindBy(xpath="(//input[@class='a-button-input'])[1]")
	private WebElement deliverToThisAddress;
	
	@FindBy(id="pp-IlQRt0-150")
	private WebElement selectPaymentMenthod;
	
	@FindBy(xpath="//input[@type='radio']")
	private List<WebElement> selectEachPayment;
	
	@FindBy(xpath="(//input[@class='a-button-input']/following-sibling::span)[1]")
	private WebElement useThisPaymentMethodBtn;
	
	@FindBy(xpath="//input[@name='ppw-claimCode']")
	private WebElement couponCode;
	
	@FindBy(name="ppw-claimCodeApplyPressed")
	private WebElement applyCode;
	
	public void clickOnApplyCode()
	{
		wait.until(ExpectedConditions.elementToBeClickable(applyCode));
		applyCode.click();
	}
	
	public void enterCouponCode()
	{
		wait.until(ExpectedConditions.visibilityOf(couponCode));
		couponCode.sendKeys("AKp456");
	}
	
	public void selectEachPaymentMethods()
	{
		for(WebElement radio : selectEachPayment) 
		{
            if(!radio.isSelected() && radio.isEnabled()) 
            {
                radio.click();
            }
        }
	}
	
	public void clickOnChangeAddressBtn()
	{
		wait.until(ExpectedConditions.elementToBeClickable(changeAddressBtn));
		changeAddressBtn.click();
	}
	
	public void clickOnSelectAddress()
	{
		wait.until(ExpectedConditions.elementToBeClickable(selectAddress));
		selectAddress.click();
	}
	
	public void clickOnDeliverToThisAddressBtn()
	{
		wait.until(ExpectedConditions.elementToBeClickable(deliverToThisAddress));
		deliverToThisAddress.click();
	}
	
	public void selectValidPaymentMethod()
	{
		wait.until(ExpectedConditions.elementToBeClickable(selectPaymentMenthod));
		selectPaymentMenthod.click();
	}
	
	public void clickOnUsePaymentMethodBtn()
	{
		wait.until(ExpectedConditions.elementToBeClickable(useThisPaymentMethodBtn));
		useThisPaymentMethodBtn.click();		
	}
	
	public CheckoutPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

}
