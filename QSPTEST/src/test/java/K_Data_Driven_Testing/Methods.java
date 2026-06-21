package K_Data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Methods {
	public String readDataFromProperty(String key) throws IOException {
		FileInputStream fis = new FileInputStream("./Testdata/LoginCredentials.property");
		Properties p = new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		return data;	
	}
    
	public String readDataFromExcel(String sheet,int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./Testdata/TestdataM2.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		return data;
	}
	
	public double readDataFromExcelForNumbers(String sheet,int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./Testdata/TestdataM2.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		double data = wb.getSheet(sheet).getRow(row).getCell(cell).getNumericCellValue();
		return data;
	}
}
