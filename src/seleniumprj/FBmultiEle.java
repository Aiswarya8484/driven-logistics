package seleniumprj;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FBmultiEle {
	 ChromeDriver driver=new ChromeDriver();
	 @Before
	 public void setup()
	 {
		driver.get("https://www.facebook.com"); 
	 }
	 @Test
	 public void test()
	 {
		 List<WebElement>li=driver.findElements(By.tagName("a"));
		 System.out.println(li.size());
	 }

}
