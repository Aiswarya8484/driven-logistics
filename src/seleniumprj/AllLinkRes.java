package seleniumprj;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllLinkRes {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com");
	}
	@Test
	public void test() throws Exception
	{
		List<WebElement>li=driver.findElements(By.tagName("a"));
		System.out.println(li.size());
		
		for(WebElement s:li)
		{
			
			String links=s.getAttribute("href");
			URL ob=new URL(links);
			HttpURLConnection con=(HttpURLConnection)ob.openConnection();
			con.connect();
			if(con.getResponseCode()==200)
			{
				System.out.println("valid");
			}
			else
			{
				System.out.println("invalid");
			}

		}
	}

}
