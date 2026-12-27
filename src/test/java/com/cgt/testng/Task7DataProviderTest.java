package com.cgt.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.cgt.utilities.TestNgDriverFactory;

public class Task7DataProviderTest {
    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = TestNgDriverFactory.create("chrome");
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"standard_user", "secret_sauce", true},
            {"locked_out_user", "secret_sauce", false},
            {"invalid_user", "wrong_password", false}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginWithDifferentCredentials(String username, String password, boolean shouldPass) {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        if (shouldPass) {
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
        } else {
            Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));
            Assert.assertTrue(driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed());
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
