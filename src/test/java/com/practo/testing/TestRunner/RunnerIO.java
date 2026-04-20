package com.practo.testing.TestRunner;

import org.testng.annotations.DataProvider;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = {"./src/test/java/com/practo/testing/FeatureFile/SearchDoctorSteps.feature"},
    glue = "com.practo.testing.StepDefinition",
    
    plugin = {
        "pretty",
        "html:target/cucumber-report.html",
        "json:target/cucumber.json",
        "junit:target/cucumber.xml"
    },
    
    monochrome = true,
    dryRun = false
)

public class RunnerIO extends AbstractTestNGCucumberTests {

    //Enables parallel execution
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}