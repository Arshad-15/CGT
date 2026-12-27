package com.cgt.testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.cgt.utilities.TestNgDriverFactory;

public class Task3LoginTest {
    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = TestNgDriverFactory.create("chrome");
        driver.manage().window().maximize();
    }

    @Test
    public void verifyValidLogin() {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        Assert.assertEquals(driver.findElement(By.cssSelector("[data-test='title']")).getText(), "Products");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
