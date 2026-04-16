package com.practo.testing.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage {
	
			
	@FindBy(className="nav-login-mobile btn-border nav-interact")
	private WebElement LoginBtn;
	
	@FindBy(xpath="//div[text()='Find Doctors' and @class='product-tab__title']")
	private WebElement FindDoctor;
	
	@FindBy(xpath="//span[@class='u-d-item up-triangle' and text()='Security & help']")
	private WebElement SecurityHelp;
	
	@FindBy(xpath="//div[@class='product-tab__title' and text()='Lab Tests']")
	private WebElement labtestbtn;
	
	@FindBy(xpath="//div[.='Surgeries']")
	private WebElement Surgeries;
	
	@FindBy(css="[class='providers-marketing nav-items nav-items--additional-link hover-dark u-d-trigger dropdown-toggle']")
	private WebElement providers;
	
	@FindBy(xpath="//a[.='Practo Prime']")
	private WebElement practo_Prime;

	
	public WebElement getLoginBtn() {
		return LoginBtn;
	}

	public WebElement getFindDoctor() {
		return FindDoctor;
	}	
	
	public WebElement getSecurityHelp() {
		return SecurityHelp;
	}
	
	public WebElement getLabtestbtn() {
		return labtestbtn;
	}
	
	public WebElement getSurgeries() {
		return Surgeries;
	}
	
	
	public WebElement getProviders() {
		return providers;
	}

	public WebElement getPracto_Prime() {
		return practo_Prime;
	}
	
	public void locatePrime() {
		getProviders().click();
		getPracto_Prime().click();
	}

	

}
