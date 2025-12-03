package remain;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class some {
 WebDriver driver;
 @BeforeTest
 public void setup()
 {
	driver=new ChromeDriver(); 
	
 }
 @BeforeMethod
 public void url()
 {
driver.get("https://imresizer.com/resize-image-to-passport-size");	 
 
 }
 @Test
 public void test1()
 {
	 driver.findElement(By.xpath("/html/body/div[1]/header/nav/div/div[2]/button/div")).click();
	 driver.switchTo()
	 driver.findElement(By.xpath("//*[@id=\"__next\"]/main/main/div/div/div/div[1]/button/div/span[2]")).click();
 }
 
 
 

}
