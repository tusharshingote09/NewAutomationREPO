// Was to upload a resume.pdf file on demoapps.Qspiders.com website by 
//create a new folder in the project as Testdata and upload a resume.pdf file in it and by giving path upload it path will be in raw convert it in string by using getAbsolutePath() and store it in varaible and in sendkeys pass the path
//  '.' will take the control to the project that is Automation and then '/' foldername '/' filename
package G_Popups;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p07_fileuploadpopup {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/fileUpload");
		File f = new File("./Testdata/resume.pdf");
		String path = f.getAbsolutePath();
		driver.findElement(By.id("fileInput")).sendKeys(path);
		Thread.sleep(5000);
		driver.close();	
	}
}