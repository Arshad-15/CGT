package com.cgt.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {
    private static final By SEARCH_FIELD = By.name("field-keywords");
    private static final By SEARCH_BUTTON = By.id("nav-search-submit-button");
    private static final By RESULT_CARDS = By.cssSelector("div[data-component-type='s-search-result']");
    private static final By PRODUCT_TITLES = By.cssSelector(
            "h2 a span, h2 span, h2 a, [data-cy='title-recipe'] h2, [data-cy='title-recipe']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    public void searchFor(String product) {
        WebElement searchField = wait.until(ExpectedConditions.elementToBeClickable(SEARCH_FIELD));
        searchField.clear();
        searchField.sendKeys(product);
        wait.until(ExpectedConditions.elementToBeClickable(SEARCH_BUTTON)).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(RESULT_CARDS));
    }

    public List<Product> getFirstFiveProducts() {
        try {
            wait.until(driver -> driver.findElements(RESULT_CARDS).stream()
                    .anyMatch(card -> !getTitle(card).isBlank()));
        } catch (TimeoutException ignored) {
            // Return what could be extracted so the test can report page and screenshot diagnostics.
        }
        List<WebElement> cards = driver.findElements(RESULT_CARDS);
        List<Product> products = new ArrayList<>();

        for (WebElement card : cards) {
            String title = getTitle(card);
            if (title.isBlank()) {
                continue;
            }
            products.add(new Product(title, getPrice(card)));
            if (products.size() == 5) {
                break;
            }
        }
        return products;
    }

    public String getPageDiagnostics() {
        String bodyText = driver.findElement(By.tagName("body")).getText().replaceAll("\\s+", " ").trim();
        if (bodyText.length() > 350) {
            bodyText = bodyText.substring(0, 350) + "...";
        }
        return "title='" + driver.getTitle() + "', url='" + driver.getCurrentUrl()
                + "', resultCards=" + driver.findElements(RESULT_CARDS).size()
                + ", pageText='" + bodyText + "'";
    }

    private String getTitle(WebElement card) {
        for (WebElement candidate : card.findElements(PRODUCT_TITLES)) {
            String[] values = {
                    candidate.getText(),
                    candidate.getAttribute("textContent"),
                    candidate.getAttribute("aria-label"),
                    candidate.getAttribute("title")
            };
            for (String value : values) {
                if (value != null && !value.isBlank()) {
                    return value.replaceAll("\\s+", " ").trim();
                }
            }
        }
        return "";
    }

    private String getPrice(WebElement card) {
        List<WebElement> accessiblePrices = card.findElements(By.cssSelector("span.a-price span.a-offscreen"));
        if (!accessiblePrices.isEmpty() && !accessiblePrices.get(0).getText().isBlank()) {
            return accessiblePrices.get(0).getText().trim();
        }

        List<WebElement> wholePrices = card.findElements(By.cssSelector("span.a-price-whole"));
        if (!wholePrices.isEmpty()) {
            String fraction = card.findElements(By.cssSelector("span.a-price-fraction")).stream()
                    .findFirst().map(WebElement::getText).orElse("00").trim();
            return wholePrices.get(0).getText().replaceAll("[^\\d,]", "").trim() + "." + fraction;
        }
        return "N/A";
    }

    public static final class Product {
        private final String name;
        private final String price;

        public Product(String name, String price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public String getPrice() {
            return price;
        }
    }
}