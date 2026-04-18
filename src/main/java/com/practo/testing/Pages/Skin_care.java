package com.practo.testing.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Skin_care {
	@FindBy(xpath="(//div[.='Skin care'])[1]")
	private WebElement skin_opt;
	
	

	public WebElement getSkin_opt() {
		return skin_opt;
	}

	
	
	public void clickSkin_opt() {
		getSkin_opt().click();
	}
	
}
