package K_Data_Driven_Testing;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class update {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./Testdata/TestdataM2.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet("StudentsData").getRow(5).getCell(3).setCellValue("Single");
		FileOutputStream fos = new FileOutputStream("./Testdata/TestdataM2.xlsx");
		wb.write(fos);
		wb.close();
	}

}
