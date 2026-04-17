package com.practo.testing.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FindDoctor {
	
	@FindBy(xpath="//input[@data-input-box-id='omni-searchbox-locality']")
	private WebElement location;
	
	@FindBy(xpath="//input[@data-input-box-id='omni-searchbox-keyword']")
	private WebElement searchdetails;
	
	@FindBy(xpath="//div[@data-qa-id='doctor_gender_section']")
	private WebElement gender;
	
	@FindBy(xpath="//div[@data-qa-id='years_of_experience_section']")
	private WebElement experience;
	
	@FindBy(xpath="//span[text()='All Filters']")
	private WebElement allFilters;
	
	@FindBy(xpath="//span[@data-qa-id='selected_dropdown_filter']")
	private WebElement sortBy;	
	
	@FindBy(xpath="//div[@class='u-color--primary uv2-spacer--xs-bottom']")
	private WebElement doctorProfile;
	
	public WebElement getLocation() {
		return location;
	}

	public WebElement getSearchdetails() {
		return searchdetails;
	}

	public WebElement getGender() {
		return gender;
	}

	public WebElement getExperience() {
		return experience;
	}

	public WebElement getAllFilters() {
		return allFilters;
	}

	public WebElement getSortBy() {
		return sortBy;
	}

	public WebElement getDoctorProfile() {
		return doctorProfile;
	}

	
	

}
