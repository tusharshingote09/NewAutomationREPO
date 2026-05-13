package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    /*
     * =========================================
     * MAIN RUN FOLDER
     * =========================================
     */

    public static String runFolderName;

    /*
     * =========================================
     * CREATE MAIN TIMESTAMP FOLDER
     * =========================================
     */

    static {

        SimpleDateFormat sdf =
                new SimpleDateFormat(
                        "yyyy-MM-dd_HH-mm-ss");

        runFolderName =
                sdf.format(new Date());
    }

    /*
     * =========================================
     * PASS SCREENSHOT
     * =========================================
     */

    public static void capturePassScreenshot(

            WebDriver driver,

            String testCaseNo,

            String stepName) {

        try {

            String folderPath =

                    System.getProperty("user.dir")

                    + File.separator

                    + "Screenshots"

                    + File.separator

                    + runFolderName

                    + File.separator

                    + "Pass"

                    + File.separator

                    + testCaseNo;

            createFolder(folderPath);

            File sourceFile =

                    ((TakesScreenshot) driver)
                    .getScreenshotAs(
                            OutputType.FILE);

            File destinationFile =

                    new File(

                            folderPath

                            + File.separator

                            + stepName

                            + ".png");

            FileUtils.copyFile(
                    sourceFile,
                    destinationFile);

            System.out.println(
                    "PASS Screenshot Captured : "
                    + destinationFile.getAbsolutePath());

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    /*
     * =========================================
     * FAIL SCREENSHOT
     * =========================================
     */

    public static void captureFailScreenshot(

            WebDriver driver,

            String testCaseNo,

            String stepName) {

        try {

            String folderPath =

                    System.getProperty("user.dir")

                    + File.separator

                    + "Screenshots"

                    + File.separator

                    + runFolderName

                    + File.separator

                    + "Fail"

                    + File.separator

                    + testCaseNo;

            createFolder(folderPath);

            File sourceFile =

                    ((TakesScreenshot) driver)
                    .getScreenshotAs(
                            OutputType.FILE);

            File destinationFile =

                    new File(

                            folderPath

                            + File.separator

                            + stepName

                            + ".png");

            FileUtils.copyFile(
                    sourceFile,
                    destinationFile);

            System.out.println(
                    "FAIL Screenshot Captured : "
                    + destinationFile.getAbsolutePath());

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    /*
     * =========================================
     * CREATE FOLDER
     * =========================================
     */

    public static void createFolder(
            String folderPath) {

        File folder =
                new File(folderPath);

        if (!folder.exists()) {

            folder.mkdirs();
        }
        

    }

        public static String testCaseNo;

        /*
         * =========================================
         * SET TEST CASE NUMBER
         * =========================================
         */

        public static void setTestCaseNo(
                String tcNo) {

            testCaseNo = tcNo;
        }

        /*
         * =========================================
         * GET TEST CASE NUMBER
         * =========================================
         */
         
        public static String getTestCaseNo() {

            return testCaseNo;
        }
}






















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

/*package utilities;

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
}*/
