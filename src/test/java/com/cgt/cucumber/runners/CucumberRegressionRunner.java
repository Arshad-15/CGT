package com.cgt.cucumber.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.cgt.cucumber.stepdefinitions", "com.cgt.cucumber.hooks"},
        tags = "@Regression",
        plugin = {"pretty", "html:target/cucumber-reports/cucumber-regression.html", "json:target/cucumber-reports/cucumber-regression.json"},
        monochrome = true
)
public class CucumberRegressionRunner extends AbstractTestNGCucumberTests {
}
