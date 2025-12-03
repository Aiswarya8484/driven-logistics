package seleniumprj;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemo {
	ChromeDriver driver=new ChromeDriver();
	@Before
	public void setup()
	{
	driver.get("https://www.google.com");	
	//System.out.println("open");
	}
	
	
	@Test
	public void test()
	{
	//System.out.println("act");
	String actual=driver.getTitle();
	String expect="google";
	if(actual.equals(expect))
	{
		System.out.println("pass");
	}
	else
	{
		System.out.println("fail");
	}
	System.out.println(actual);
	}
	
	
	@Test
	public void test1()
	{
		 String actual1= driver.getPageSource();
		   String expected1="Gmail";
		   if(actual1.contains(expected1))
		   {
			   System.out.println("pass");   
		   }
		   else
		   {
			   System.out.println("fail");
		   }
		    
	}
	
	@Test
	public void test2()
	{
		driver.findElement(By.name("q")).sendKeys("selenium");
		
	}
	
	@After
	public void close(){
		{
			driver.close();
			//System.out.println("close browser");
		}
	}

}
