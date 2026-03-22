package utility;
import java.io.File;
import java.io.IOException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenersLogic implements ITestListener
{
	public static WebDriver driver;

	@Override
	public void onTestSuccess(ITestResult result) 
	{
		ITestListener.super.onTestSuccess(result);
		Reporter.log("Test case is passed!!");
		TakesScreenshot ts=(TakesScreenshot) driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File destination=new File("C:\\Users\\abhij\\eclipse-workspace\\Amazon\\Screenshot\\Pass\\pass.png");
		try 
		{
			FileHandler.copy(source, destination);
		}
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		ITestListener.super.onTestSuccess(result);
		Reporter.log("Test case is passed!!");
		TakesScreenshot ts=(TakesScreenshot) driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File destination=new File("C:\\Users\\abhij\\eclipse-workspace\\Amazon\\Screenshot\\Fail\\failed.png");
		try 
		{
			FileHandler.copy(source, destination);
		}
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	
	}	
}