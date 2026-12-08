package Data_Driven_Testing;


import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel_Test {
	public static void main(String[] args) throws EncryptedDocumentException, IOException
	{
		//Location of File
		//FileInputStream fis = new FileInputStream("‪C:\\Users\\91889\\Downloads\\single.xlsx");
		FileInputStream fis = new FileInputStream("C:\\Users\\91889\\OneDrive\\Documents\\Selenium_excel.xlsx");

		//Open Workbook in Read mode
		Workbook wb = WorkbookFactory.create(fis);
		 
		//Connect with sheet 
		Sheet sh = wb.getSheet("Sheet1");
		
		// Connect with 1st row
		Row r = sh.getRow(1);
		
		// connect with 2nd cell and read the string data 
		Cell c = r.getCell(2);
		

		String data = c.getStringCellValue();
		System.out.println(data);
		wb.close();
	}

}
