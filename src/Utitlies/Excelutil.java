package Utitlies;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutil {
	
	public static String getCellvalue(String xl,String sheet,int r,int c)
	{
		try
		{
			File f=new File(xl);
			FileInputStream fi=new FileInputStream (f);
			XSSFWorkbook wb=new XSSFWorkbook(fi);
			
			
		}
		
	}
	

}
