package seleniumprj;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BlazeDemo {
	ChromeDriver driver=new ChromeDriver();
	@Before
	public void setup()
	{
		driver.get("https://blazedemo.com/register");
	}
	@Test
	public void test()
	{
		driver.findElement(By.id("name")).sendKeys("abc");
		driver.findElement(By.name("company")).sendKeys("sddff");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("abc@gmail.com");
		driver.findElement(By.name("password")).sendKeys("234445");
		driver.findElement(By.name("password_confirmation")).sendKeys("234445");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
}
