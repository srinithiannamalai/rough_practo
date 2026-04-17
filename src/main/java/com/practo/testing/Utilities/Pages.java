package com.practo.testing.Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.practo.testing.Pages.*;

public class Pages {
	public static Medicines_page mp;
	public static Skin_care sc;
	public static Popular_prod pp;
	public static medicine_in_acne mia;
	public static loginPage lp;
	public static diapers_page dp;
	public static Baby_category bc;
	public static Acne_care ac;
	
	public static void loadAllPages(WebDriver driver) {
		mp = PageFactory.initElements(driver, Medicines_page.class);
		sc = PageFactory.initElements(driver, Skin_care.class);
		pp = PageFactory.initElements(driver, Popular_prod.class);
		mia = PageFactory.initElements(driver, medicine_in_acne.class);
		lp = PageFactory.initElements(driver, loginPage.class);
		dp = PageFactory.initElements(driver, diapers_page.class);
		bc = PageFactory.initElements(driver, Baby_category.class);
		ac = PageFactory.initElements(driver, Acne_care.class);
		
	}
}
