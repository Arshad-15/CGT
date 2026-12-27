package com.cgt.testng;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.cgt.testng.pages.InventoryPage;
import com.cgt.testng.pages.LoginPage;
import com.cgt.utilities.TestNgDriverFactory;

public class Task10MiniFrameworkTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @BeforeMethod
    public void setup() {
        driver = TestNgDriverFactory.create("chrome");
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
    }

    @Test
    public void completeMiniFrameworkFlow() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(inventoryPage.isProductsPageDisplayed(), "Products page should be displayed");

        inventoryPage.searchBySorting("Name (A to Z)");
        inventoryPage.addFirstProductToCart();
        Assert.assertEquals(inventoryPage.getCartCount(), "1");

        inventoryPage.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
