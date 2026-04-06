Feature: Validate Ion HomePage analytics page.
  Scenario: Verify the analytics page and click data portal link
    Given user is on Ion Homepage "ion_url"
    And user "accepts" the cookies banner if shown
    And user hovers on analytics header
    And user clicks on "Data_portal" link
    And user verifies the label on data portal page