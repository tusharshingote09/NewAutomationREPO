/*package utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

public class ScreenshotUtils {

    
     * =========================================
     * EXECUTION TIMESTAMP FOLDER
     * =========================================
     

    public static String executionFolderName =
            new SimpleDateFormat(
                    "yyyy-MM-dd_HH-mm-ss")
                    .format(new Date());

    
     * =========================================
     * CAPTURE SCREENSHOT
     * =========================================
     

    public static void captureScreenshot(

            WebDriver driver,

            String status,

            String testCaseName,

            String stepName) {

        try {

            
             * =====================================
             * CREATE FOLDER PATH
             * =====================================
             

            String folderPath =

                    System.getProperty("user.dir")

                    + File.separator

                    + "Screenshots"

                    + File.separator

                    + executionFolderName

                    + File.separator

                    + status

                    + File.separator

                    + testCaseName;

            
             * =====================================
             * CREATE FOLDERS
             * =====================================
             

            File folder = new File(folderPath);

            if (!folder.exists()) {

                folder.mkdirs();
            }

            
             * =====================================
             * TAKE SCREENSHOT
             * =====================================
             

            File sourceFile =

                    ((TakesScreenshot) driver)
                            .getScreenshotAs(
                                    OutputType.FILE);

            
             * =====================================
             * DESTINATION FILE
             * =====================================
             

            File destinationFile =

                    new File(

                            folderPath

                            + File.separator

                            + stepName

                            + ".png");

            
             * =====================================
             * COPY FILE
             * =====================================
             

            FileUtils.copyFile(
                    sourceFile,
                    destinationFile);

            System.out.println(

                    "Screenshot Saved : "

                    + destinationFile.getAbsolutePath());

        }

        catch (Exception e) {

            System.out.println(
                    "Screenshot Failed");

            e.printStackTrace();
        }
    }
}
*/

package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

public class ScreenshotUtils {

	public static void takeScreenshot(WebDriver driver, String status, String tcName, String stepName) {

		try {

			String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

			String path = "Screenshots/" + timestamp + "/" + status + "/" + tcName;

			File folder = new File(path);

			folder.mkdirs();

			TakesScreenshot ts = (TakesScreenshot) driver;

			File src = ts.getScreenshotAs(OutputType.FILE);

			File dest = new File(path + "/" + stepName + ".png");

			FileUtils.copyFile(src, dest);

		} catch (IOException e) {

			e.printStackTrace();
		}
	}
}
