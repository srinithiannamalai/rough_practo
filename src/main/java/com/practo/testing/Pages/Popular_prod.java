package com.practo.testing.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Popular_prod {
	@FindBy(xpath="//div[.='NAN PRO 2 REFILL  400GM']")
	private WebElement nan_pro;
	
	public WebElement getNan_Pro() {
		return nan_pro;
	}
	public void clickNan_pro() {
		getNan_Pro().click();
	}
}
