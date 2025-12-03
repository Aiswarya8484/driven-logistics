package seleniumprj;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
	ChromeDriver driver=new ChromeDriver();
	@Before
	public void setup()
	{
		
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void test()
	{
		 WebElement day = driver.findElement(By.xpath("//*[@id=\"tblcrtac\"]/tbody/tr[22]/td[3]/select[1]"));
		 Select  d=new Select(day);
		 d.selectByValue("05");
		 List<WebElement> day1 = d.getOptions();
		 System.out.println(day1.size());
		 
		 WebElement month = driver.findElement(By.xpath("//*[@id=\"tblcrtac\"]/tbody/tr[22]/td[3]/select[2]"));
		 Select m=new Select(month);
		 m.selectByIndex(3);
		 List<WebElement> mon = m.getOptions();
		 System.out.println(mon.size());
		 
		 WebElement year = driver.findElement(By.xpath("//*[@id=\"tblcrtac\"]/tbody/tr[22]/td[3]/select[3]"));
		 Select y=new Select(year);
		 y.selectByVisibleText("2019");
		 List<WebElement> yea = y.getOptions();
		 System.out.println(yea.size());
		
	}
}


