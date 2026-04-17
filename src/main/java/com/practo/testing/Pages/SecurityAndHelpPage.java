package com.practo.testing.Pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SecurityAndHelpPage {

    WebDriver driver;

    public SecurityAndHelpPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[contains(text(),'Security & help')]")
    private WebElement securityHelp;

    @FindBy(xpath = "//span[text()='Help']")
    private WebElement help;

    @FindBy(id = "s")
    private WebElement search;

    @FindBy(xpath = "//span[text()='Search']")
    private WebElement searchBtn;

    public void goToHelp() {
        securityHelp.click();
        help.click();
    }

    public void enterSearch(String text) {
        search.clear();
        search.sendKeys(text);
    }

    public void clickSearch() {
        searchBtn.click();
    }
}