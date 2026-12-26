package com.cgt.tests;

import java.nio.file.Path;
import java.util.List;

import com.cgt.base.BaseClass;
import com.cgt.pages.SearchPage;
import com.cgt.pages.SearchPage.Product;
import com.cgt.utilities.ConfigReader;
import com.cgt.utilities.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class ProductSearchTest extends BaseClass {
    @Test
    public void searchProductTest() {
        launchBrowser();
        launchUrl();

        String productQuery = ConfigReader.getValue("searchProduct");
        SearchPage searchPage = new SearchPage(driver);
        searchPage.searchFor(productQuery);

        Path screenshot = ScreenshotUtil.capture(driver, "product-search");
        List<Product> products = searchPage.getFirstFiveProducts();
        Assert.assertEquals(products.size(), 5,
                "Expected five extractable products. Screenshot: " + screenshot.toAbsolutePath()
                        + ". Page diagnostics: " + searchPage.getPageDiagnostics());

        printReport(products, productQuery, screenshot);
    }

    private void printReport(List<Product> products, String query, Path screenshot) {
        String line = "-".repeat(86);
        System.out.println("\n" + line);
        System.out.printf("%-4s | %-52s | %s%n", "No.", "Product Name", "Price");
        System.out.println(line);
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            String name = product.getName().length() > 52
                    ? product.getName().substring(0, 49) + "..."
                    : product.getName();
            System.out.printf("%-4d | %-52s | %s%n", i + 1, name, product.getPrice());
        }
        System.out.println(line);
        System.out.println("Search Query : " + query);
        System.out.println("Browser Used : " + browserName);
        System.out.println("Execution By : Maven Command / runTest.bat");
        System.out.println("Screenshot   : " + screenshot.toAbsolutePath());
        System.out.println("Build Status : SUCCESS");
        System.out.println(line);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        closeBrowser();
    }
}