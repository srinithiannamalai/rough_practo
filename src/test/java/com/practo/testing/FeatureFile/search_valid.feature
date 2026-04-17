Feature: Excel Data Driven Search

Scenario: Search using Excel data
Given open the browser
And load the url "https://www.practo.com"
When user is on Help page
And user reads search data from excel and searches
Then relevant help articles should be displayed