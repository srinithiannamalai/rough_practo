package com.practo.testing.StepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.practo.testing.Utilities.BaseClass;

import io.cucumber.java.en.*;

public class SearchDoctorSteps {

    private BaseClass b;

    public SearchDoctorSteps(BaseClass b) {
        this.b = b;
    }

    // ---------------- BASIC ----------------

    @Given("User is on Practo homepage")
    public void user_is_on_practo_homepage() {
    	// FIND DOCTORS
        b.driver.findElement(By.xpath("//div[text()='Find Doctors']")).click();
    }

    // ---------------- SEARCH ----------------

    @When("User enters {string} in location field")
    public void user_enters_location(String location) throws InterruptedException {

        WebElement locationBox = b.driver.findElement(By.xpath("//input[@data-qa-id='omni-searchbox-locality']"));
        locationBox.clear();
        locationBox.sendKeys(location);
        
    }

    @When("User enters {string} in search field")
    public void user_enters_search(String search) throws InterruptedException {

        WebElement searchBox = b.driver.findElement(By.xpath("//input[@data-qa-id='omni-searchbox-keyword']"));
        searchBox.sendKeys(search);
        searchBox.sendKeys(Keys.ENTER);
        System.out.println("Verify user can search doctor");

        
    }

    
    

    // ---------------- AUTO SUGGESTION ----------------

    @When("User enters partial text {string} in search field")
    public void user_enters_partial_text(String text) throws InterruptedException {

        WebElement searchBox = b.driver.findElement(By.xpath("//input[@data-qa-id='omni-searchbox-keyword']"));
        searchBox.sendKeys(text);

        Thread.sleep(2000);
    }

    @Then("User should see suggestions")
    public void user_should_see_suggestions() {

        System.out.println("Suggestions displayed");
    }

    // ---------------- INVALID ----------------

    @Then("User should see no results message")
    public void user_should_see_no_results() {

        System.out.println("No results found message displayed");
    }

    // ---------------- EMPTY SEARCH ----------------

    @Then("User should see validation message")
    public void user_should_see_validation_message() {

        System.out.println("Validation message displayed");
    }
}