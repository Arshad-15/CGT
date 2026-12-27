package com.cgt.cucumber.stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.cgt.cucumber.hooks.CucumberHooks;
import com.cgt.cucumber.pages.CucumberLoginPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
    private CucumberLoginPage loginPage;

    private CucumberLoginPage getLoginPage() {
        if (loginPage == null) {
            WebDriver driver = CucumberHooks.getDriver();
            loginPage = new CucumberLoginPage(driver);
        }
        return loginPage;
    }

    @Given("user is on the SauceDemo login page")
    public void userIsOnLoginPage() {
        getLoginPage().open();
    }

    @When("user enters username and password")
    public void userEntersCredentials(String username, String password) {
        getLoginPage().login(username, password);
    }

    @And("user clicks the login button")
    public void userClicksLoginButton() {
        getLoginPage().clickLoginButton();
    }

    @Then("user should see the Products page")
    public void userShouldSeeProductsPage() {
        Assert.assertTrue(getLoginPage().isProductsPageDisplayed(),
                "Products page was not displayed after successful login");
    }

    @Then("login result should be {string}")
    public void loginResultShouldBe(String expectedResult) {
        if ("success".equalsIgnoreCase(expectedResult)) {
            Assert.assertTrue(getLoginPage().isProductsPageDisplayed(),
                    "Valid credentials should open the Products page");
        } else {
            Assert.assertTrue(getLoginPage().isLoginFailureDisplayed(),
                    "Invalid credentials should show a login error");
        }
    }
}