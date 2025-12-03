package seleniumprj;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazon {
	ChromeDriver driver;
   @Before
   public void setup()
   {
	   driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");	
   }
   @Test
   public void test()
   {
	     driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("mobiles",Keys.ENTER);
	     driver.findElement(By.xpath("//span[@id='nav-cart-count']")).click(); //cart
	     driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']")).click();//signIn
	     driver.findElement(By.xpath("//input[@name='email']")).sendKeys("asdf@gmail.com");
	     driver.findElement(By.xpath("//input[@id='continue']")).click(); //continue
	     driver.navigate().back();
	     driver.navigate().back();
	     driver.navigate().back();
	     driver.findElement(By.xpath("// i [@class='hm-icon nav-sprite']")).click();        
	     
   }
	
}
