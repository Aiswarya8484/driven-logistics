package seleniumprj;

import org.openqa.selenium.chrome.ChromeDriver;

public class FB {

	public static void main(String[] args) {
	    ChromeDriver driver=new  ChromeDriver();
	    driver.get("https://www.facebook.com/Login/");
	    
	    String  actualtitle=driver.getTitle();
	    String expectedtitle="Facebook";
	    if(actualtitle.equals(expectedtitle))
	    {
	    	System.out.println("pass");
	    }
	    else
	    {
	    	System.out.println("fail");
	    }
	    
	    String actual= driver.getPageSource();
		   String expected="Email";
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
