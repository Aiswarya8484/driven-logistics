package TestNG;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parametertest {
	
	@Parameters("a")
	@Test
	public void main(String v)    //v=a
	{
		System.out.println("values is  "+v);
	}

}
