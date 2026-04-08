Feature: Validate Ion HomePage analytics page.
  Scenario: Verify the analytics page and click data portal link
    Given user is on Ion Homepage "ion_url"
    And user "accepts" the cookies banner if shown
    And user hovers on analytics header
    And user clicks on "Data_portal" link
    And user verifies the label on data portal page

  Scenario Outline: Verify login on sauce demo website
    Given user is on "sauce_demo" web application
    And user enters "<username>" and "<password>"
    Then user should redirect to home page
    Examples:
      | username                  | password     |
      | standard_user             | secret_sauce |
      | performance_glitch_user   | secret_sauce |
      | problem_user              | secret_sauce |