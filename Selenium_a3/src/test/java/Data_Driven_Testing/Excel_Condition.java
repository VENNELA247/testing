package Data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel_Condition {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		FileInputStream fis = new FileInputStream("C:\\Users\\91889\\OneDrive\\Documents\\Selenium_excel.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet2");
		int rowcount=sh.getLastRowNum();
		for(int i=1;i<rowcount;i++) {
			Row r =sh.getRow(i);
			String col1=r.getCell(0).toString();
			String col2=r.getCell(1).toString();
			System.out.println(col1+"\t"+col2);
			
			wb.close();
		}
	}
}
 