package utils;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CoreUI {
	
	//Wait Methods

    public static WebElement waitForElement(
            WebDriver driver,
            WebElement element,
            int minutes) {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofMinutes(minutes));

        return wait.until(
                ExpectedConditions.visibilityOf(element));
    }

    
    //Java Script Executor
    public static void setTextJS(
            WebDriver driver,
            WebElement element,
            String text) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].value=arguments[1];",
                element,
                text);
    }

    public static void clickJS(
            WebDriver driver,
            WebElement element) {
    	JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                element);
    }
    
    
    //uniue Text
    public static String getUniqueText() {

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "yyyyMMddHHmmss");

        return now.format(formatter);
    }

    
    
   
}
