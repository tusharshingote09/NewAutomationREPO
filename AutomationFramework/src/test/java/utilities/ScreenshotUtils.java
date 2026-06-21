package utilities;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    private static String rootFolder;

    static {
        // Creates a unique folder for each execution run
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm").format(new Date());
        rootFolder = System.getProperty("user.dir") + "/Screenshots/Run_" + timestamp;
    }

    public static void capture(WebDriver driver, String tcID, String stepName) {
        try {
            // Structure: Screenshots/Run_Timestamp/TC_01/Step_1.png
            String filePath = rootFolder + "/" + tcID + "/" + stepName + ".png";

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(filePath));
        } catch (IOException e) {
            System.err.println("Screenshot capture failed for " + stepName + ": " + e.getMessage());
        }
    }
    public void takeStep(String tcID, String stepName) {
        ScreenshotUtils.capture(driver, tcID, stepName);
    }
	}
}