package com.cgt.base;

import com.cgt.utilities.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public abstract class BaseClass {
    protected WebDriver driver;
    protected String browserName;

    protected void launchBrowser() {
        browserName = ConfigReader.getValue("browser");
        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else {
            throw new IllegalArgumentException("Unsupported browser '" + browserName + "'. Use chrome, edge, or firefox.");
        }
        driver.manage().window().maximize();
    }

    protected void launchUrl() {
        if (driver == null) {
            throw new IllegalStateException("Launch a browser before opening the URL.");
        }
        driver.get(ConfigReader.getValue("url"));
    }

    protected void closeBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}