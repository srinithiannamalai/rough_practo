Feature: Medicine Search

  Scenario Outline:
 Verify user can search valid medicine and view details

    Given User opens the Practo website
    When User enters a valid "<medicine name>" in the search box
    And User clicks on the search button
    Then User should see the medicine details page
    
    Examples:
		|medicine name|
		|paracetamol|
		|amaxelin|
		|dulcoflex|