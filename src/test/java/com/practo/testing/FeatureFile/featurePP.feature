Feature: Get free trial for clinic software

Background:
  Given load the browser
  And load the url "https://www.practo.com/"
  When home page is loaded
  And navigate to providers and practo prime
  When practo prime page is loaded
  And go to contact us page

# 🔹 Scenario 1: Basic form
Scenario Outline: Submit free trial basic details
  When contact us page opened
  And select the free trial for software
  And enter the name "<name>"
  And enter the mobile number "<number>"
  And select yes
  And click start button
  Then validate the page

Examples:
  | name   | number    |
  | abc123 | 6578      |
  | 123abc | 67578064  |
