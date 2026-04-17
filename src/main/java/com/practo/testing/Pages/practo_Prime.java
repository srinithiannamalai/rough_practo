package com.practo.testing.Pages;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class practo_Prime {
	@FindBy(css="a[class='nav-login button-click btn-border']")
	WebElement contactUs;

	public WebElement getContactUs() {
		return contactUs;
	}
	
	public void clickContactus(){
		getContactUs().click();
	}

}
