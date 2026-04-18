Feature: Invalid Search

Scenario: Search with numeric input
Given open the browser
And load the url "https://www.practo.com"
When user is on Help page
And user enters invalid search term "0000"
And clicks on search button
Then search results page should be displayed

Scenario: Verify fallback articles
Given open the browser
And load the url "https://www.practo.com"
When user is on Help page
And user enters invalid search term "@@@"
And clicks on search button
Then fallback help articles should be displayed