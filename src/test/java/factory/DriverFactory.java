package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import config.ConfigReader;

public class DriverFactory { 

    private static WebDriver driver;

    public static WebDriver initDriver() {
        String browser = ConfigReader.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        // add more browsers here (e.g., firefox, edge) if needed

        return driver;
    }

    public static WebDriver getDriver() {
        return driver;
    }
}
