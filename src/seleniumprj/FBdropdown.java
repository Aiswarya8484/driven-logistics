package seleniumprj;


import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FBdropdown {
	ChromeDriver driver=new ChromeDriver();
	@Before
	public void setup()
	{
		driver.get("https://upload.facebook.com/reg/");
	}
	@Test
	public void test()
	{
		WebElement day = driver.findElement(By.xpath("//*[@id=\"day\"]"));
		Select d=new Select(day);
		d.selectByValue("15");
		List<WebElement>lis=d.getOptions();
		System.out.println(lis.size());
		
		
		WebElement mon = driver.findElement(By.xpath("//*[@id=\"month\"]"));
		Select m=new Select(mon);
		m.selectByIndex(0);  
		
		WebElement ya = driver.findElement(By.xpath("//*[@id=\"year\"]"));
		Select y=new Select(ya);
		y.selectByVisibleText("2005");
		
		
	}	



}
