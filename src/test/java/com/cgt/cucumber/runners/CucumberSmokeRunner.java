package com.cgt.cucumber.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.cgt.cucumber.stepdefinitions", "com.cgt.cucumber.hooks"},
        tags = "@Smoke",
        plugin = {"pretty", "html:target/cucumber-reports/cucumber-smoke.html", "json:target/cucumber-reports/cucumber-smoke.json"},
        monochrome = true
)
public class CucumberSmokeRunner extends AbstractTestNGCucumberTests {
}
