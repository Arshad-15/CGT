package com.cgt.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.cgt.utilities.TestNgDriverFactory;

public class Task6AssertionsTest {
    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = TestNgDriverFactory.create("chrome");
        driver.manage().window().maximize();
    }

    @Test
    public void verifyTitleUrlDisplayedEnabledAndSelected() {
        driver.get("https://www.saucedemo.com/");

        Assert.assertTrue(driver.getTitle().toLowerCase().contains("swag"));
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));

        WebElement loginButton = driver.findElement(By.id("login-button"));
        Assert.assertTrue(loginButton.isDisplayed(), "Login button should be displayed");
        Assert.assertTrue(loginButton.isEnabled(), "Login button should be enabled");

        driver.get("data:text/html,<html><body><input id='agree' type='checkbox'></body></html>");
        WebElement agree = driver.findElement(By.id("agree"));
        Assert.assertFalse(agree.isSelected(), "Checkbox should start unselected");
        agree.click();
        Assert.assertTrue(agree.isSelected(), "Checkbox should be selected after click");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
