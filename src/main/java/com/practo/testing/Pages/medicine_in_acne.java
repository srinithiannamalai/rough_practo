package com.practo.testing.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class medicine_in_acne {

	
	@FindBy(xpath="(//button[.='ADD'])[1]")
	private WebElement add_btn;
	
	@FindBy(xpath="//span[.='112.50']")
	private WebElement medicine_btn;

	public WebElement getAdd_btn() {
		return add_btn;
	}

	public WebElement getMedicine_btn() {
		return medicine_btn;
	}
	
	public void click_med_btn() {
		getAdd_btn().click();
		getMedicine_btn().click();
	}
	
	
	
	
	
}
