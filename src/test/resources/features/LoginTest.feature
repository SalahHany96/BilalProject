Feature: Property Turkey Login and Navigation
  As a user of Property Turkey PMS
  I want to be able to log in and navigate to the properties page
  So that I can manage properties effectively

  @login
  Scenario: Successful login and navigation to properties page
    Given I navigate to the Property Turkey login page
    When I log in with email "mohamad.adwords@gmail.com" and password "qaz321"
    And I click on the card scale element
    And I click on the properties link
    Then I should be navigated to the properties page
    And I process all continue buttons    until page "3"
    
  @translate
  Scenario: Process all translate buttons
    Given I navigate to the Property Turkey login page
    When I log in with email "mohamad.adwords@gmail.com" and password "qaz321"
    And I click on the card scale element
    And I click on the properties link
    Then I should be navigated to the properties page
    And I process all translate buttons until page "110"

    1