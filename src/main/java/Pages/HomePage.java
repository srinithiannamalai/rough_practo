package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage {
	@FindBy(css="[class='providers-marketing nav-items nav-items--additional-link hover-dark u-d-trigger dropdown-toggle']")
	private WebElement providers;
	
	@FindBy(xpath="//a[.='Practo Prime']")
	private WebElement practo_Prime;

	public void getProviders() {
		providers.click();
	}

	public void getPracto_Prime() {
		practo_Prime.click();
	}
	
	

}
