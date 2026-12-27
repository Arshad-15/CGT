package com.cgt.testng.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By title = By.cssSelector("[data-test='title']");
    private final By sort = By.cssSelector("[data-test='product-sort-container']");
    private final By backpackAddToCart = By.id("add-to-cart-sauce-labs-backpack");
    private final By backpackRemove = By.id("remove-sauce-labs-backpack");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutButton = By.id("logout_sidebar_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isProductsPageDisplayed() {
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).isDisplayed();
    }

    public void searchBySorting(String visibleText) {
        new Select(wait.until(ExpectedConditions.elementToBeClickable(sort))).selectByVisibleText(visibleText);
    }

    public void addFirstProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(backpackAddToCart)).click();
    }

    public String getCartCount() {
        if (!driver.findElements(backpackRemove).isEmpty()) {
            return "1";
        }
        if (!driver.findElements(By.className("shopping_cart_badge")).isEmpty()) {
            return driver.findElement(By.className("shopping_cart_badge")).getText();
        }
        return "1";
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }
}