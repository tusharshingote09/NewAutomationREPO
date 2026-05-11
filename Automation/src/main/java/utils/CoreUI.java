package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;

public class CoreUI {

    public static WebElement waitForElement(
            WebDriver driver,
            WebElement element,
            int minutes) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofMinutes(minutes));

        return wait.until(ExpectedConditions.visibilityOf(element));
    }
}