Feature: Empty Search

Scenario: Search with empty input
Given open the browser
And load the url "https://www.practo.com"
When user is on Help page
And user leaves search field empty
And clicks on search button
Then system should handle input without crashing