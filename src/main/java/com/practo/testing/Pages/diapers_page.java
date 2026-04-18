package com.practo.testing.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class diapers_page {
	
	@FindBy(xpath="//div[.='Pampers Active Baby Diapers (L)']")
	private WebElement baby_prod_pampers;

	public WebElement getBaby_prod_pampers() {
		return baby_prod_pampers;
	}
	public void baby_prod_pampers() {
		getBaby_prod_pampers().click();
	}
	
	

}
