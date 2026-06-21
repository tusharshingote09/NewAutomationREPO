package utilities;

import java.io.*;
import java.nio.file.*;
import java.text.*;
import java.time.Duration;
import java.util.Date;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import base.BaseTest;

public class ScreenshotUtils {

    /*
     * =========================================
     * TIMESTAMP FOLDER
     * =========================================
     */

    public static String timestampFolder;

    static {

        SimpleDateFormat sdf =

                new SimpleDateFormat(
                        "yyyy-MM-dd_HH-mm-ss");

        timestampFolder =
                sdf.format(new Date());
    }

    /*
     * =========================================
     * CAPTURE STEP SCREENSHOT
     * =========================================
     */

    public static void captureStepScreenshot() {

        try {

            WebDriver driver =
                    BaseTest.driver;

            waitForPageToLoad(driver);

            String tempFolder =

                    System.getProperty("user.dir")

                    + File.separator

                    + "Screenshots"

                    + File.separator

                    + timestampFolder

                    + File.separator

                    + "Temp";

            createFolder(tempFolder);

            File sourceFile =

                    ((TakesScreenshot) driver)

                    .getScreenshotAs(
                            OutputType.FILE);

            String screenshotPath =

                    tempFolder

                    + File.separator

                    + StepManager.currentStepName

                    + ".png";

            File destinationFile =
                    new File(screenshotPath);

            FileUtils.copyFile(
                    sourceFile,
                    destinationFile);

            StepManager.currentTempScreenshotPath =
                    screenshotPath;

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    /*
     * =========================================
     * MOVE TO PASS
     * =========================================
     */

    public static void moveToPassFolder() {

        moveScreenshot("Pass");
    }

    /*
     * =========================================
     * MOVE TO FAIL
     * =========================================
     */

    public static void moveToFailFolder() {

        moveScreenshot("Fail");
    }

    /*
     * =========================================
     * MOVE SCREENSHOT
     * =========================================
     */

    public static void moveScreenshot(
            String status) {

        try {

            String targetFolder =

                    System.getProperty("user.dir")

                    + File.separator

                    + "Screenshots"

                    + File.separator

                    + timestampFolder

                    + File.separator

                    + status

                    + File.separator

                    + StepManager.currentTcNo;

            createFolder(targetFolder);

            File sourceFile =
                    new File(
                            StepManager
                            .currentTempScreenshotPath);

            File destinationFile =

                    new File(

                            targetFolder

                            + File.separator

                            + StepManager.currentStepName

                            + ".png");

            Files.move(

                    sourceFile.toPath(),

                    destinationFile.toPath(),

                    StandardCopyOption.REPLACE_EXISTING);

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    /*
     * =========================================
     * WAIT FOR PAGE LOAD
     * =========================================
     */

    public static void waitForPageToLoad(
            WebDriver driver) {

        try {

            WebDriverWait wait =

                    new WebDriverWait(

                            driver,

                            Duration.ofSeconds(10));

            wait.until(

                    webDriver ->

                    ((JavascriptExecutor) webDriver)

                    .executeScript(

                            "return document.readyState")

                    .equals("complete"));

            Thread.sleep(500);

        }

        catch (Exception e) {

        }
    }

    /*
     * =========================================
     * CREATE FOLDER
     * =========================================
     */

    public static void createFolder(
            String path) {

        File folder =
                new File(path);

        if(!folder.exists()) {

            folder.mkdirs();
        }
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
}*/
