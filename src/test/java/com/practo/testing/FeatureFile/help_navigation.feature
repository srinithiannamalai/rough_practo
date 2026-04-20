Feature: Help Navigation

Scenario: Navigate to Help page successfully
Given open the browser
And load the url "https://www.practo.com"
When click on Security & help
And click on Help option
Then user should be redirected to Help page

Scenario: Verify Help page loads correctly
Given open the browser
And load the url "https://www.practo.com"
When user is on Help page
Then Help page content should be displayed