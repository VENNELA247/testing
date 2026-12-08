package Data_Driven_Testing;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel_Multi_Test {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		FileInputStream fis = new FileInputStream("C:\\Users\\91889\\OneDrive\\Documents\\Selenium_excel.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("sheet1");
        Row row = sh.getRow(4);
        Cell c =row.createCell(4);
        c.setCellType(CellType.STRING);
        
        c.setCellValue("fail");
        
        //to writemode in excel
        FileOutputStream fos = new FileOutputStream("C:\\Users\\91889\\OneDrive\\Documents\\Selenium_excel.xlsx");
        wb.write(fos);
        wb.close();
       System.out.println("====EXCECUTED====");
	}


}

