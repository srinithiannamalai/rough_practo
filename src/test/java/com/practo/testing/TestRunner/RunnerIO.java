package com.practo.testing.TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
<<<<<<< HEAD
=======

@CucumberOptions(features= {"./src/test/java/com/practo/testing/FeatureFile/SearchDoctorSteps.feature"},
glue="com.practo.testing.StepDefinition",
//dryRun=true
dryRun=false
)
public class RunnerIO extends AbstractTestNGCucumberTests {
	
	
>>>>>>> 10c7850baa2dfc20918278cd84c0d23db6d7e318

@CucumberOptions(features= {"./src/test/java/com/practo/testing/FeatureFile/FeatureFile.feature"},glue="com.practo.testing.StepDefinition",dryRun=false)
public class RunnerIO extends AbstractTestNGCucumberTests{

	
}

