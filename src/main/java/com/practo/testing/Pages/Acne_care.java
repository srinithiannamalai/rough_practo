package com.practo.testing.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Acne_care {
	
	@FindBy(xpath="(//div[.='Acne care'])[2]")
	private WebElement Acne_care_opt;
	
	public WebElement getAcne_care_opt() {
		return Acne_care_opt;
	}
	
	public void clickAcne_care() {
		getAcne_care_opt().click();
	}
	
}
