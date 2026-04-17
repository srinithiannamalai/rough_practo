package com.practo.testing.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class congratulationsPage {
	@FindBy(id="practiceEmail")
	private WebElement email;
	
	@FindBy(id="practiceName")
	private WebElement practicename;
	
	@FindBy(name="practiceSpecialization")
	private WebElement practicespeciality;
	
	@FindBy(name="practiceCountry")
	private WebElement practicecountry;
	
	@FindBy(name="practiceCity")
	private WebElement practicecity;
	
	@FindBy(css="input[id='deselect-assistedSale']")
	private WebElement assistedsale;
	
	@FindBy(css="button[class='ui primary button start-trial-button ng-binding']")
	private WebElement starttrialbutton;

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPracticename() {
		return practicename;
	}

	public WebElement getPracticespeciality() {
		return practicespeciality;
	}

	public WebElement getPracticecountry() {
		return practicecountry;
	}

	public WebElement getPracticecity() {
		return practicecity;
	}

	public WebElement getAssistedsale() {
		return assistedsale;
	}

	public WebElement getStarttrialbutton() {
		return starttrialbutton;
	}
	
	//business logic
	
	public void giveDetailsCp(String email,String pn,String ps,String pCountry,String pCity) {
		getEmail().sendKeys(email);
		getPracticename().sendKeys(pn);
		getPracticespeciality().sendKeys(ps);
		getPracticecountry().sendKeys(pCountry);
		getPracticecity().sendKeys(pCity);
		getAssistedsale().click();
		getStarttrialbutton().click();
	}
	
}
