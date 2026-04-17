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

# 🔹 Scenario 2: Full form
Scenario Outline: Submit full free trial form
  When contact us page opened
  And select the free trial for software
  And enter the name "<name>"
  And enter the mobile number "<number>"
  And select yes
  And click start button
  Then validate the page
  And enter the mail id "<mail>"
  And enter the practice name "<practiceName>"
  And enter the practice capacity "<capacity>"
  And enter the practice speciality "<speciality>"
  And enter the country "<country>"
  And enter the city "<city>"
  And select assisted click start
  Then verify the page

Examples:
  | name   | number    | mail          | practiceName | capacity | speciality | country | city     |
  | abc123 | 6578      | test@mail.com | Clinic1      | 10       | Dental     | India   | Chennai  |
  | 123abc | 67578064  | demo@mail.com | Clinic2      | 20       | General    | India   | Mumbai   |