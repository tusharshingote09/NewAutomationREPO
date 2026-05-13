package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.CoreUI;
import utilities.PropertyUtils;
import org.testng.annotations.Listeners;
import listeners.TestListener;

@Listeners(TestListener.class)
public class BaseTest {

    public static WebDriver driver;

    @BeforeMethod
    public void setup() {

        String browser =
                PropertyUtils.getProperty("browser");

        if(browser.equalsIgnoreCase("chrome")) {

            WebDriverManager
                    .chromedriver()
                    .setup();

            driver = new ChromeDriver();
        }

        else if(browser.equalsIgnoreCase("edge")) {

            WebDriverManager
                    .edgedriver()
                    .setup();

            driver = new EdgeDriver();
        }

        else if(browser.equalsIgnoreCase("firefox")) {

            WebDriverManager
                    .firefoxdriver()
                    .setup();

            driver = new FirefoxDriver();
        }
        CoreUI.setDriver(driver);
        driver.manage().window().maximize();

        driver.get(
                PropertyUtils.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {

            driver.quit();
        }
    }
}