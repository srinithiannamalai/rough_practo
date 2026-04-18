package com.practo.testing.Pages;



import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.practo.testing.Utilities.*;

public class Medicines_page{
	
	@FindBy(xpath="//div[.='Surgeries']")
	private WebElement Surgeries;
	
	@FindBy(xpath="//div[.='Medicines']")
	private WebElement Medicines;
	
	@FindBy(xpath="//input[@placeholder='Search for medicines, health products and more']")
	private WebElement search_box;
	
	@FindBy(xpath="//a[contains(@href,'skin-care')]//img")
	private WebElement health_cond_based;
	
	@FindBy(xpath="//a[contains(@href,'baby-care')]//img")
	private WebElement Categories_based;
	
	@FindBy(xpath="//img[@class='u-img-fit--height u-b-center' and @alt='NESTLE INDIA LTD NAN PRO 2 REFILL  400GM 400GM POWDER']")
	private WebElement popular_prod_based;
	
	@FindBy(xpath="//h3[.='INTRODUCING CONSULTATION DESK']")
	private WebElement consult_btn;
	
	@FindBy(xpath="//h3[.='INTRODUCING FAST DELIVERY']")
	private WebElement delivery_btn;

	public WebElement getSurgeries() {
		return Surgeries;
	}

	public WebElement getMedicines() {
		return Medicines;
	}

	public WebElement getSearch_box() {
		return search_box;
	}

	public WebElement getHealth_cond_based() {
		return health_cond_based;
	}

	public WebElement getCategories_based() {
		return Categories_based;
	}

	public WebElement getPopular_prod_based() {
		return popular_prod_based;
	}

	public WebElement getConsult_btn() {
		return consult_btn;
	}

	public WebElement getDelivery_btn() {
		return delivery_btn;
	}
	
	public void search(String med_name) {
		getSearch_box().sendKeys(med_name);
		getSearch_box().click();
	}
	public void health_cond() {
		getHealth_cond_based().click();
	}
	public void categories() {
		getCategories_based().click();
		
	}
	public void popular_prod() {
		getPopular_prod_based().click();
	}
	public void consult() {
		getConsult_btn().click();
	}
	public void delivery() {
		getDelivery_btn().click();
	}

	
	
}
