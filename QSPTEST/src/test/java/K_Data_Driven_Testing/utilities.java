package K_Data_Driven_Testing;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

public class utilities {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		Methods m = new Methods();
		String data = m.readDataFromExcel("StudentsData", 3, 1);
		double data1 = m.readDataFromExcelForNumbers("studentsData", 5, 0);
		System.out.println(data);
		System.out.println(data1);
	}
}
