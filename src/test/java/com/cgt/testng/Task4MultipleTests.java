package com.cgt.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.cgt.utilities.TestNgDriverFactory;

public class Task4MultipleTests {
    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = TestNgDriverFactory.create("chrome");
    }

    @Test
    public void loginTest() {
        openSauceDemoLogin();
        Assert.assertTrue(driver.findElement(By.id("login-button")).isDisplayed());
    }

    @Test
    public void searchTest() {
        driver.get("https://www.wikipedia.org/");
        Assert.assertTrue(driver.findElement(By.id("searchInput")).isDisplayed());
    }

    @Test
    public void logoutTest() {
        openSauceDemoLogin();
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));
    }

    private void openSauceDemoLogin() {
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
