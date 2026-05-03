package common.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.automation.stepdefinitions", "common.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/index.html",
                "json:target/cucumber-reports/cucumber.json",
                "html:target/reports/cucumber-html-report",
                "json:target/reports/cucumber.json",
                "pretty:target/reports/cucumber-html-pretty",
                "usage:target/reports/cucumber-usage",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "junit:target/reports/cucumber-results.xml",
        },
        monochrome = true,
        dryRun = false
)
public class TestRunner {
        @AfterClass
        public static void writeExtentReport() {
        }
}
