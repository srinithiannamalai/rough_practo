package com.practo.testing.Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DoctorProfile {
	
	@FindBy(xpath="//button[@data-qa-id='book_button']")
	private WebElement BookBtn;
	
	//bookingtime
	@FindBy(xpath="(//div[@data-qa-id='slot_time'])[2]")
	private WebElement BookingTime;


	public WebElement getBookBtn() {
		return BookBtn;
	}

	public WebElement getBookingTime() {
		return BookingTime;
	}
	
	public void bookAppointment()
	{
		getBookBtn().click();
		getBookingTime().click();
	}
	
	
	

}
