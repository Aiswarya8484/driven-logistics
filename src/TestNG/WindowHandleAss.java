package TestNG;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandleAss {
	WebDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
	}
	@BeforeMethod
	public void urlloading()
	{
		driver.get("https://www.amazon.in/");
	}
	@Test
	public void test1()
	{
		
			 
				driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("mobile phones");
				driver.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]")).click();
				String actual=driver.getTitle();
				String Exp="amazon.in";
				if(actual.equals(Exp))
				{
					
				
					System.out.println("pass");
				}
				else
				{
					System.out.println("fail");
				}
				
				JavascriptExecutor js=(JavascriptExecutor)driver;
				js.executeScript("arguments[0].scrollIntoView();",driver.findElement(By.xpath("//*[@id=\"search\"]/div[1]/div[1]/div/span[1]/div[1]/div[3]/div/div/div/div/span/div/div/div/div[1]/div/div[2]/div/span/a/div/img")));
			             String parentwindow = driver.getWindowHandle();
			             System.out.println("parent window title"+driver.getTitle());
			             driver.findElement(By.xpath("//*[@id=\"search\"]/div[1]/div[1]/div/span[1]/div[1]/div[3]/div/div/div/div/span/div/div/div/div[1]/div/div[2]/div/span/a/div/img")).click();
			             driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			             Set<String> mulwindow = driver.getWindowHandles();
			             for(String handle:mulwindow)
			             {
			            	 System.out.println(handle);
			            	 if(!handle.equalsIgnoreCase(parentwindow))
			            	 {
			            		 driver.switchTo().window(handle);
			            	 JavascriptExecutor jse=(JavascriptExecutor)driver;
			            	//jse.executeScript("window.scrollBy(0,250", " ");
			            	jse.executeScript("arguments[0].scrollIntoView();",driver.findElement(By.xpath("/html/body/div[2]/div/div[5]/div[3]/div[1]/div[4]/div/div[1]/div/div[1]/div/div/div[2]/div/div[2]/div/form/div/div/div[32]/div/fieldset/div[2]/div[1]/div/label/span/a")));
			            		 
			            		 driver.findElement(By.xpath("/html/body/div[2]/div/div[5]/div[3]/div[1]/div[4]/div/div[1]/div/div[1]/div/div/div[2]/div/div[2]/div/form/div/div/div[38]/div[1]/span/span/span/input")).click();
			            		 driver.findElement(By.xpath("//*[@id=\"attach-sidesheet-view-cart-button\"]/span/input")).click();
			            		 driver.close();
			            		 
			            	 }
			            	 driver.switchTo().window(parentwindow);
			             }
					 }
			  
			  
			  
			  
			
	}


