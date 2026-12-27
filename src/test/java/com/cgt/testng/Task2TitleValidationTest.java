package com.cgt.testng;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.cgt.utilities.TestNgDriverFactory;

public class Task2TitleValidationTest {
    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = TestNgDriverFactory.create("chrome");
    }

    @Test
    public void verifyWikipediaTitle() {
        driver.get("https://www.wikipedia.org/");
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("wikipedia"),
                "Unexpected title: " + driver.getTitle());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
