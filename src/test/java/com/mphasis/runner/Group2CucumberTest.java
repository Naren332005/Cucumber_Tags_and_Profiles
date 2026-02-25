package com.mphasis.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
 
@CucumberOptions(
        features = "src/test/resources/features",                 // path to your .feature files
        glue = {"com.mphasis.steps"},                      // step defs package
        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber.json",
                "timeline:target/timeline"                        // optional nice timeline
        },
        monochrome = true,
        tags = "@group2"                                          // default; override via -Dcucumber.filter.tags
)
public class Group2CucumberTest extends AbstractTestNGCucumberTests {
 
    // Enable parallel execution if needed (optional)
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}