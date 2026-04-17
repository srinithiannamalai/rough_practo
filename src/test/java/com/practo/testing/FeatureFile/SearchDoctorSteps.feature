Feature: Doctor Search Functionality

Background:
Given User is on Practo homepage

Scenario Outline: Verify user can search doctors
When User enters "<Location>" in location field
And User enters "<Search>" in search field


Examples:
  | Location  | Search            |
  | Bangalore | Dr. Sharma       |
  | Bangalore | Fortis Hospital  |
  | Bangalore | Dermacare Clinic |

Scenario: Auto-suggestion for search
Given User is on Practo homepage
When User enters "Bangalore" in location field
And User enters partial text "Dr. Sha" in search field
Then User should see suggestions

Scenario: Invalid location search
Given User is on Practo homepage
When User enters "XYZ123" in location field
And User enters "Dr. Sharma" in search field

Then User should see no results message

Scenario: Empty search validation
Given User is on Practo homepage
Then User should see validation message