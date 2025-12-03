package seleniumprj;

import org.openqa.selenium.chrome.ChromeDriver;

public class googleprgm2 {
	
	public static void main(String[] args) {
		
	    ChromeDriver driver=new  ChromeDriver();
	    driver.get("https://www.google.com");
	    String actual= driver.getPageSource();
	   String expected="Gmail";
	   if(actual.contains(expected))
	   {
		   System.out.println("pass");   
	   }
	   else
	   {
		   System.out.println("fail");
	   }
	    
	}

}
