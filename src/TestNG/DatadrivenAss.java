package TestNG;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatadrivenAss {
	

		WebDriver driver;
		@BeforeTest
		public void set()
		{
			driver=new ChromeDriver();
		}
		@BeforeMethod
		public void url() 
		{
			driver.get("https://www.saucedemo.com/v1/");
		}
		@Test
		public void test() throws IOException
		{
			File f=new File("C:\\SELENIUM\\demo.xlsx");
			FileInputStream fi=new FileInputStream(f);
			XSSFWorkbook wb= new XSSFWorkbook(fi);
			XSSFSheet sh=wb.getSheet("Sheet1");
			System.out.println(sh.getLastRowNum());
			
			for(int i=1;i<=sh.getLastRowNum();i++)
			{
				String username=sh.getRow(i).getCell(0).getStringCellValue();
			    System.out.println("username="+username);
			    String paswrd=sh.getRow(i).getCell(1).getStringCellValue();
			    System.out.println("password="+paswrd);
			    
			    driver.findElement(By.xpath(paswrd)).clear();
			    driver.findElement(By.xpath(paswrd)).sendKeys(username);
			    driver.findElement(By.xpath(paswrd)).clear();
			    driver.findElement(By.xpath(paswrd)).sendKeys(paswrd );;


			    
			}
					
		}
		
	}


