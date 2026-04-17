package com.practo.testing.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class contactUsPage {
	@FindBy(xpath="//select[@name='interested']")
	private WebElement interest;
	
	@FindBy(xpath="//option[@value='Software to manage my Practice efficiently']")
	private WebElement freeTrial;
	
	@FindBy(name="name")
	private WebElement username;
	
	@FindBy(name="number")
	private WebElement number;
	
	@FindBy(xpath="//label[.='Yes']")
	private WebElement yesOrNo;
	
	@FindBy(xpath="//input[@class='btn blue']")
	private WebElement startButton;

	public WebElement getInterest() {
		return interest;
	}

	public WebElement getFreeTrial() {
		return freeTrial;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getNumber() {
		return number;
	}

	public WebElement getYesOrNo() {
		return yesOrNo;
	}
	
	public WebElement clickStratTrial() {
		return startButton;
	}
	
	//bussiness logic

	public void applyForTrial(String un,String number) {
		getInterest().click();
		getFreeTrial().click();
		getUsername().sendKeys(un);
		getNumber().sendKeys(number);
		getYesOrNo().click();
		clickStratTrial().click();
	}

}

