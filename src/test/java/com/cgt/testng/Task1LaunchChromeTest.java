package com.cgt.testng;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.cgt.utilities.TestNgDriverFactory;

public class Task1LaunchChromeTest {
    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = TestNgDriverFactory.create("chrome");
        driver.manage().window().maximize();
    }

    @Test
    public void launchChrome() {
        driver.get("https://www.wikipedia.org/");
        Assert.assertNotNull(driver.getTitle());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
