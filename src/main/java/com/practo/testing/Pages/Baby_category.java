package com.practo.testing.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Baby_category {
	@FindBy(xpath="//div[contains(text(),'Diapers and wipes')] ")
	private WebElement diaper_wipes;
	
	public WebElement getDiaper_wipes() {
		return diaper_wipes;
	}
	
	public void click_diaper() {
		getDiaper_wipes().click();
	}
	
}
