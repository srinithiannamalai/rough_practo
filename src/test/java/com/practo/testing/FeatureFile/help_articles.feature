Feature: Help Articles

Scenario: Verify help articles are displayed
Given open the browser
And load the url "https://www.practo.com"
When user is on Help page
Then list of help articles should be visible

Scenario: Verify help articles are clickable
Given open the browser
And load the url "https://www.practo.com"
When user is on Help page
And user clicks any help article
Then article should open successfully 