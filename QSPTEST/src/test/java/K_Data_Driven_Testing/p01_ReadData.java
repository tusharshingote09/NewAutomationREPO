package K_Data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class p01_ReadData {
	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./Testdata/LoginCredentials.property");
		Properties  p = new Properties();
		p.load(fis);
		String URL = p.getProperty("url");
		String un = p.getProperty("username");
		String pass = p.getProperty("password");
		System.out.println(URL);
		System.out.println(un);
		System.out.println(pass);
	}

}
