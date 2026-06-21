//was to get the data from the excel sheet and print it on the console.
// for string value use getStringCellValue().
// for string value use getNumericCellValue().
package K_Data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class p04_ReadDat_from_Excel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./Testdata/TestdataM2.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("StudentsData");
		Row ro = sh.getRow(5);
		Cell ce = ro.getCell(0);// For Numeric Value
		double data = ce.getNumericCellValue();// For Numeric Value
		Cell ce1 = ro.getCell(1);// For String Value
		String data1 = ce1.getStringCellValue();// For String Value
		System.out.println(data);// For Numeric Value
		System.out.println(data1);// For String Value
		
	}

}
