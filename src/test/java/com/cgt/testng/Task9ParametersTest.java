package com.cgt.testng;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.cgt.utilities.TestNgDriverFactory;

public class Task9ParametersTest {
    private WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void setup(String browser) {
        driver = TestNgDriverFactory.create(browser);
        driver.manage().window().maximize();
    }

    @Test
    public void launchBrowserFromTestngXml() {
        driver.get("https://www.wikipedia.org/");
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("wikipedia"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
