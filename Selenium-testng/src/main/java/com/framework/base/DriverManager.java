package com.framework.base;

import com.framework.config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/**
 * DriverManager – ThreadLocal WebDriver factory.
 * Supports chrome | firefox | edge.
 * Each thread (parallel test) gets its own driver instance.
 */
public class DriverManager {

    private static final Logger log = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    private DriverManager() {}

    public static void initDriver() {
        ConfigReader cfg = ConfigReader.getInstance();
        String  browser  = System.getProperty("browser", cfg.getBrowser()).toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", String.valueOf(cfg.isHeadless())));

        log.info("Browser: {} | headless: {}", browser, headless);
        WebDriver driver;

        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions fox = new FirefoxOptions();
                if (headless) fox.addArguments("--headless");
                driver = new FirefoxDriver(fox);
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edge = new EdgeOptions();
                if (headless) edge.addArguments("--headless");
                driver = new EdgeDriver(edge);
                break;
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chrome = new ChromeOptions();
                if (headless) chrome.addArguments("--headless=new");
                chrome.addArguments("--no-sandbox", "--disable-dev-shm-usage",
                                    "--window-size=1920,1080", "--disable-notifications");
                driver = new ChromeDriver(chrome);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driverThread.set(driver);
        log.info("Driver initialised: {}", driver.getClass().getSimpleName());
    }

    public static WebDriver getDriver() {
        WebDriver d = driverThread.get();
        if (d == null) throw new IllegalStateException("Driver not initialised. Call initDriver() first.");
        return d;
    }

    public static void quitDriver() {
        WebDriver d = driverThread.get();
        if (d != null) {
            try { d.quit(); } catch (Exception e) { log.warn("Quit error: {}", e.getMessage()); }
            finally { driverThread.remove(); }
        }
    }
}
