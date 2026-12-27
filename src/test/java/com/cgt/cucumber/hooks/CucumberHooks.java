package com.cgt.cucumber.hooks;

import org.openqa.selenium.WebDriver;

import com.cgt.utilities.TestNgDriverFactory;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class CucumberHooks {
    private static WebDriver driver;

    @Before
    public void setUp() {
        driver = TestNgDriverFactory.create("chrome");
        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public static WebDriver getDriver() {
        return driver;
    }
}
