package drivenlogistics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class logistics {
	WebDriver driver;
	@BeforeTest
    public void setup()
    {
		driver=new ChromeDriver();
		driver.get("https://driversupplychain.com/BetaTest/login.aspx");
		driver.manage().window().maximize();
    }
	@Test
	public void test1()
	{
		driver.findElement(By.xpath("/html/body/div/div/div/form/div[3]/input")).sendKeys("RTLCHN");
		driver.findElement(By.xpath("/html/body/div/div/div/form/div[4]/input")).sendKeys("RTLCHN");
		driver.findElement(By.xpath("/html/body/div/div/div/form/div[5]/input")).click();
		driver.findElement(By.xpath("//*[@id=\"DIVClient47\"]/li[1]/a")).click();
		driver.findElement(By.xpath("/html/body/form/aside/div[2]/div/ul/div/li[1]/ul/li/a")).click();
		driver.findElement(By.xpath("/html/body/form/div[5]/section/div[2]/div/div/div/div/div[2]/div/div[1]/div/div[2]/div[3]/input")).click();
		
		
		
		for (String handle : driver.getWindowHandles()) {
		    driver.switchTo().window(handle);
		    if (driver.getCurrentUrl().contains("expectedUrlPart")) {
		        break;
		    }
		}

		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
        driver.findElement(By.xpath("/html/body/form/div[3]/table[1]/tbody/tr[2]/td/input")).sendKeys("9637410852");
		driver.findElement(By.xpath("/html/body/form/div[3]/table[2]/tbody/tr[2]/td[1]/input")).sendKeys("AMMU");
	/*	driver.findElement(By.xpath("/html/body/form/div[3]/table[2]/tbody/tr[2]/td[2]/input")).sendKeys("52");
		driver.findElement(By.xpath("/html/body/form/div[3]/table[3]/tbody/tr[2]/td/textarea")).sendKeys("ASDFGHJKL");
    	driver.findElement(By.xpath("/html/body/form/div[3]/table[3]/tbody/tr[4]/td/textarea")).sendKeys("ZXCVBNM");
		driver.findElement(By.xpath("/html/body/form/div[3]/table[4]/tbody/tr[2]/td/select")).sendKeys("Kerala");
		driver.findElement(By.xpath("/html/body/form/div[3]/table[5]/tbody/tr[2]/td/select")).sendKeys("Ernakulam");
		driver.findElement(By.xpath("/html/body/form/div[3]/table[6]/tbody/tr[2]/td[1]/input")).sendKeys("688537");
		driver.findElement(By.xpath("/html/body/form/div[3]/table[6]/tbody/tr[2]/td[2]/input")).sendKeys("kochi");
		driver.findElement(By.xpath("/html/body/form/div[3]/table[7]/tbody/tr[2]/td/input")).sendKeys("7410852963");
		driver.findElement(By.xpath("/html/body/form/div[3]/table[8]/tbody/tr/td[1]/input")).click();
		*/


	}
	
	
}
