package com.practo.testing.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginPage {
	
	@FindBy(id="username")
	private WebElement Username;
	
	@FindBy(id="password")
	private WebElement Password;
	
	@FindBy(id="login")
	private WebElement Loginbtn;
	
	public WebElement getUsername() {
		return Username;
	}

	
	public WebElement getPassword() {
		return Password;
	}

	
	public WebElement getLoginbtn() {
		return Loginbtn;
	}

	
	public void loginToApp(String un,String pwd)
	{
		getUsername().sendKeys(un);
		getPassword().sendKeys(pwd);
		getLoginbtn().click();
		
		
	}

}
