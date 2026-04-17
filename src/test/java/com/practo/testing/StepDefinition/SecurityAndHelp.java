package com.practo.testing.StepDefinition;
import Utility.ExcelReader;
import java.time.Duration;
import java.util.List;

import Pages.SecurityAndHelpPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import io.cucumber.java.en.*;
// sample comment
public class SecurityAndHelp {

    WebDriver driver;
    SecurityAndHelpPage sh;

    public SecurityAndHelp() {
        driver = Hooks.driver;
        sh = new SecurityAndHelpPage(driver);
    }

    // =========================
    // BASIC
    // =========================
    @Given("open the browser")
    public void open_the_browser() {
        // handled in Hooks
    }

    @Given("load the url {string}")
    public void load_the_url(String url) {
        driver.get(url);
    }

    // NAVIGATION (POM USED)
    @When("click on Security & help")
    public void click_on_security_help() {
        sh.goToHelp();   
    }

    @When("click on Help option")
    public void click_on_help_option() {
        // already handled in goToHelp()
    }

    @Then("user should be redirected to Help page")
    public void user_should_be_redirected_to_help_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("help"),
                " Not redirected to Help page");
    }

    @When("user is on Help page")
    public void user_is_on_help_page() {
        sh.goToHelp();   
    }

    @Then("Help page content should be displayed")
    public void help_page_content_should_be_displayed() {
        Assert.assertTrue(driver.getPageSource().contains("Help"),
                "Help page not loaded");
    }

    // ARTICLES
    @Then("list of help articles should be visible")
    public void list_of_help_articles_should_be_visible() {
        Assert.assertTrue(driver.findElements(By.xpath("//h2 | //h3")).size() > 0,
                " Articles not visible");
    }

    @When("user clicks any help article")
    public void user_clicks_any_help_article() {
        driver.findElement(By.xpath("(//h2 | //h3)[1]")).click();
    }

    @Then("article should open successfully")
    public void article_should_open_successfully() {
        Assert.assertTrue(driver.getPageSource().length() > 0,
                " Article not opened");
    }

    // SEARCH (POM USED)
    @When("user enters valid search term {string}")
    public void user_enters_valid_search_term(String term) {
        sh.enterSearch(term);  
    }

    @When("user enters invalid search term {string}")
    public void user_enters_invalid_search_term(String term) {
        sh.enterSearch(term);   
    }

    @When("clicks on search button")
    public void clicks_on_search_button() {
        sh.clickSearch();  
    }

    @Then("relevant help articles should be displayed")
    public void relevant_help_articles_should_be_displayed() {
        Assert.assertTrue(driver.findElements(By.xpath("//h2 | //h3")).size() > 0,
                " No results displayed");
    }

    @Then("search results page should be displayed")
    public void search_results_page_should_be_displayed() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        boolean resultsDisplayed = wait.until(ExpectedConditions
                .presenceOfAllElementsLocatedBy(
                        By.xpath("//h1[contains(text(),'Search Results')] | //h2 | //h3")
                )).size() > 0;

        Assert.assertTrue(resultsDisplayed,
                " Search results not displayed");
    }

    @Then("fallback help articles should be displayed")
    public void fallback_help_articles_should_be_displayed() {
        Assert.assertTrue(driver.findElements(By.xpath("//h2 | //h3")).size() > 0,
                " No fallback results shown");
    }

    // EMPTY SEARCH
    @When("user leaves search field empty")
    public void user_leaves_search_field_empty() {
        sh.enterSearch("");   
    }

    @Then("system should handle input without crashing")
    public void system_should_handle_input_without_crashing() {
        Assert.assertTrue(driver.getPageSource().length() > 0,
                "Page crashed");
    }

    @When("user performs empty search")
    public void user_performs_empty_search() {
        sh.enterSearch("");
        sh.clickSearch();
    }

    @Then("system should show safe fallback behavior")
    public void system_should_show_safe_fallback_behavior() {
        Assert.assertTrue(driver.findElements(By.xpath("//h2 | //h3")).size() > 0,
                " No fallback behavior");
    }

    // EXTRA
    @When("user performs search with valid input")
    public void user_performs_search_with_valid_input() {
        sh.enterSearch("case studies");
        sh.clickSearch();
    }

    @Then("results page should be displayed properly")
    public void results_page_should_be_displayed_properly() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        boolean resultsDisplayed = wait.until(ExpectedConditions
                .presenceOfAllElementsLocatedBy(
                        By.xpath("//h1[contains(text(),'Search Results')] | //h2 | //h3")
                )).size() > 0;

        Assert.assertTrue(resultsDisplayed,
                " Results page not proper");
    }

    @When("search results page is displayed")
    public void search_results_page_is_displayed() {
        user_performs_search_with_valid_input();
    }

    @Then("contact support option should be visible")
    public void contact_support_option_should_be_visible() {
        Assert.assertTrue(driver.getPageSource().contains("Contact"),
                " Contact support not visible");
    }
    @When("user reads search data from excel and searches")
    public void user_reads_search_data_from_excel_and_searches() {

        List<String> data = ExcelReader.getSearchData();

        for (String value : data) {

            System.out.println("Searching for: " + value);

            sh.enterSearch(value);
            sh.clickSearch();

            try {
                Thread.sleep(3000); //  (to SEE values)
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
          @When("user clicks any article from results")
    public void user_clicks_any_article_from_results() {
        driver.findElement(By.xpath("(//h2 | //h3)[1]")).click();
    }

    @Then("article content should be displayed")
    public void article_content_should_be_displayed() {
        Assert.assertTrue(driver.getPageSource().length() > 0,
                " Article content not displayed");
    }

    @When("article page is opened")
    public void article_page_is_opened() {
        user_clicks_any_article_from_results();
    }

    @Then("article details should be visible")
    public void article_details_should_be_visible() {
        Assert.assertTrue(driver.getPageSource().length() > 0,
                " Article details missing");
    }
}