package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class EbayMosOver {
	
	WebDriver driver;
	@BeforeTest
	public void setup()
	{
	driver=new ChromeDriver();	
	}
	public void url()
	{
		driver.get("https://www.ebay.com/");
	}
	@Test
	public void test()
	{
		Actions act=new Actions(driver);
		WebElement Rclick=driver.findElement(By.xpath("/html/body/div[5]/div[1]/div/div[1]/ul/li[3]"));
		act.moveToElement(Rclick).perform();
	//	WebElement DoubleC=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		
		
	}

}
