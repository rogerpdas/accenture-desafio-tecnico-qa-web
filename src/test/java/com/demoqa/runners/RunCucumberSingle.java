package com.demoqa.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.demoqa.steps"},
        plugin = {"pretty", "summary", "html:target/cucumber-report/single.html"},
        tags = "@regressivo"
)
public class RunCucumberSingle extends AbstractTestNGCucumberTests {

    @Override
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
