package com.practo.testing.TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features= {"./src/test/java/com/practo/testing/FeatureFile/FeatureFile.feature"},glue="com.practo.testing.StepDefinition",dryRun=false)
public class RunnerIO extends AbstractTestNGCucumberTests{

	
}
