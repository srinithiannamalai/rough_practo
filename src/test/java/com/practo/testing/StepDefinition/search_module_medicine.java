package com.practo.testing.StepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import com.practo.testing.Utilities.BaseClass;
import com.practo.testing.Utilities.Pages;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class search_module_medicine{
	private BaseClass bc;
	public search_module_medicine(BaseClass bc) {
		this.bc=bc;
	}
	
	
	@Given("User opens the Practo website")
	public void user_opens_the_practo_website() {
	    // Write code here that turns the phrase above into concrete actions
	    Pages.lp.loginToApp("9944370355", "Group10@pec");
	   
	}
	@When("User enters a valid {string} in the search box")
	public void user_enters_a_valid_in_the_search_box(String string) {
	    // Write code here that turns the phrase above into concrete actions
		Pages.mp.getSurgeries().click();
	    Pages.mp.getMedicines().click();
	    Pages.mp.search(string);
	}
	@When("User clicks on the search button")
	public void user_clicks_on_the_search_button() {
	    // Write code here that turns the phrase above into concrete actions
		Actions ac = new Actions(bc.driver);
		ac.moveToElement(bc.driver.findElement(By.xpath("//div[.='Paracetamol 500 Mg Tablet']"))).perform();
		
	}
	@Then("User should see the medicine details page")
	public void user_should_see_the_medicine_details_page() {
	    // Write code here that turns the phrase above into concrete actions
		bc.driver.findElement(By.xpath("//div[.='Paracetamol 500 Mg Tablet']")).click();
	    
	}
	
}
