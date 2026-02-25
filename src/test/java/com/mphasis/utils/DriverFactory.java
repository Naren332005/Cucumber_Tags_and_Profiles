package com.mphasis.utils;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
 
/**
* Thread-safe WebDriver factory.
* Kept package name as requested: com.mphasis.uils (note: "uils", not "utils")
*/
public class DriverFactory {
 
    private static final ThreadLocal<WebDriver> TL_DRIVER = new ThreadLocal<>();
 
    public static WebDriver getDriver() {
        return TL_DRIVER.get();
    }
 
    public static void initDriver() {
        if (TL_DRIVER.get() == null) {
            ChromeOptions options = new ChromeOptions();
 
            // Headless toggle via system property: -Dheadless=true
            if ("true".equalsIgnoreCase(System.getProperty("headless", "false"))) {
                options.addArguments("--headless=new", "--window-size=1280,800");
            } else {
                options.addArguments("--start-maximized");
            }
 
            // Add any stability args for CI if needed
            options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
 
            WebDriver driver = new ChromeDriver(options);
            TL_DRIVER.set(driver);
        }
    }
 
    public static void quitDriver() {
        WebDriver driver = TL_DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                TL_DRIVER.remove();
            }
        }
    }
}