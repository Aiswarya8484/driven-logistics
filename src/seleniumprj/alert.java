package seleniumprj;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class alert {
	ChromeDriver driver=new ChromeDriver();
	@Before
	public void setup()
	{
		driver.get("file:///C:/Users/ACER/OneDrive/%E6%96%87%E6%A1%A3/Desktop/alert.html");
		
	}
	@Test
	public void test()
	{
		driver.findElement(By.xpath("/html/body/input[1]")).click();
		
	//	driver.switchTo().alert().accept();
		Alert a=driver.switchTo().alert();
		String actual =a.getText();
		System.out.println(actual);
		if(actual.equals("hello"))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fails");
		}
		
		a.accept();
		
		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("abc");
		driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("def");
		
	}

}
