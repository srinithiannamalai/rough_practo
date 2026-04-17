package com.practo.testing.StepDefinition;

import java.io.IOException;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.practo.testing.Utilities.AllUtilityFunctions;
import com.practo.testing.Utilities.BaseClass;
import com.practo.testing.Utilities.Pages;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hook extends AllUtilityFunctions {

    private BaseClass b;

    public Hook(BaseClass b) {
        this.b = b;
    }

    @Before
    public void setUp() throws IOException {

        // Read data from properties file
        String url = getPropertyKeyValue("url");
        String mobileno = getPropertyKeyValue("mobileno");
        String password = getPropertyKeyValue("password");

        // Open browser
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");

        b.driver = new ChromeDriver(options);
        configMaximizedBrowser(b.driver);
        waitForElementToLoad(b.driver,20);
        

        // Open website
        b.driver.get(url);

        // Load pages
        Pages.loadAllPages(b.driver);

        // Login
        Pages.hp.getLoginBtn().click();
        elementTObeVisible(b.driver, Pages.lp.getUsername(), 10);
        Pages.lp.loginToApp(mobileno, password);
    }

    @After
    public void tearDown() {

        if (b.driver != null) {
            b.driver.quit();
        }
    }
}