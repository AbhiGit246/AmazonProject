package utility;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
public class BaseClass extends ListenersLogic 
{
	@Parameters("browser")
	@BeforeMethod
	public void launchBrowser(String nameOfBrowser) throws InterruptedException 
	{
		if(nameOfBrowser.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		if(nameOfBrowser.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		if(nameOfBrowser.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		driver.navigate().refresh();
	}
	@AfterMethod
	public void quit() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
	}
	
	
}
