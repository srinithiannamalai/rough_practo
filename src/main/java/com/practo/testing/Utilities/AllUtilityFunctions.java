package com.practo.testing.Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AllUtilityFunctions {
	
	//read
	public String getPropertyKeyValue(String key) throws IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/Reader/common.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String value=prop.getProperty(key);
		return value;
	}
	
	//manage
	//maximize
	public void configMaximizedBrowser(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	
	//timeouts
	public void waitForElementToLoad(WebDriver driver,int second)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(second));
	}
	
	//explicit wait (clickable)
	public void elementTobeClickable(WebDriver driver,WebElement element,int second)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(second));
		wait.until(ExpectedConditions.elementToBeClickable(element));
		
	}
	//explicit wait (visible)
	public void elementTObeVisible(WebDriver driver,WebElement element,int second)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(second));
		wait.until(ExpectedConditions.visibilityOf(element));
		
	}
	
	//alert
	
	public void handleAlert(WebDriver driver)
	{
		driver.switchTo().alert().accept();
	}

}
