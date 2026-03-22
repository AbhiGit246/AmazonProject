package utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ExcelLogic extends ListenersLogic
{
	@Test
	public void loginToAmazon(String emailId, String pass)
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement email=driver.findElement(By.name("email"));
		email.sendKeys(emailId);
		WebElement pwd=driver.findElement(By.name("pass"));
		pwd.sendKeys(pass);
	}
	
	@DataProvider
	public void loginWihDiffCred() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\abhij\\eclipse-workspace\\Amazon\\ExcelUtitlies\\excelSheet.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String un1=wb.getSheet("LoginPage").getRow(0).getCell(0).getStringCellValue();
		String pwd1=wb.getSheet("LoginPage").getRow(1).getCell(0).getStringCellValue();
		
		Object[][] obj=new Object[3][2];
		obj[0][0]=un1;
		obj[1][0]=pwd1;
	}

}
