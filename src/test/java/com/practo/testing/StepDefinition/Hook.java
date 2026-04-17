package com.practo.testing.StepDefinition;



import java.io.IOException;


import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.practo.testing.Utilities.AllUtilityFunctions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import com.practo.testing.Utilities.*;

// this class will handle pre and post condition for step definition
public class Hook extends AllUtilityFunctions {
	// call the driver base using dependency injection - DI 
	private BaseClass b;
	
	public Hook(BaseClass b) {
		this.b = b;
	}
	
	// this part is dependency injection
	
	
	// setup precondition
	@Before
	public void setUp() throws IOException{
		// read data from property file
		b.driver = new ChromeDriver();
		enterUrl(b.driver,"https://www.practo.com/");
		Pages.loadAllPages(b.driver);
		configMaximizedBrowser(b.driver);
		waitForElementsToLoad(b.driver,20);
		}
	
	@After
	public void tearDown() {
		// logout of application
		b.driver.quit();
	}

}
