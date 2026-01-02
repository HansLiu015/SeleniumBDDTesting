Feature: Test Basketball England registration page

  Scenario Outline: Create a user with correct information
    Given I am using "<browser>"
    And I open the "<url>"
    When I enter "<birthday>", "<name>", "<surname>", "<email>", "<password>" and "<confirmpass>"
    And I check the necessary checkboxes
    And I press confirm and join
    Then I get to a new page
    And I get a membership number "<expected>"

  Examples:
    | browser | url                                                                 | birthday   | name  | surname | email                     | password  | confirmpass | expected |
    | edge    | D:\EC\Testautomatisering och programmering\BasketTest\Register.html | 01/01/2000 | Hasse | Test    | hassetestmail@gmail.com   | asdasd123 | asdasd123   | A104955  |
    | chrome  | D:\EC\Testautomatisering och programmering\BasketTest\Register.html | 02/02/2002 | Bob   | Testare | hassetestmail+1@gmail.com | asdasd123 | asdasd123   | A104955  |

  Scenario: Create user without surname
    Given I am using "edge"
    And I open the "D:\EC\Testautomatisering och programmering\BasketTest\Register.html"
    When I enter "01/01/2000", "Hasse", "", "hassetestmail@gmail.com", "asdasd123" and "asdasd123"
    And I check the necessary checkboxes
    And I press confirm and join
    Then I get an error with the text "Last Name is required" displayed

  Scenario: Create user with mismatched password
    Given I am using "chrome"
    And I open the "D:\EC\Testautomatisering och programmering\BasketTest\Register.html"
    When I enter "01/01/2000", "Hasse", "Test", "hassetestmail@gmail.com", "asdasd123" and "asdasd"
    And I check the necessary checkboxes
    And I press confirm and join
    Then I get an error with the text "Password did not match" displayed

  Scenario: Create user without checking terms and conditions
    Given I am using "edge"
    And I open the "D:\EC\Testautomatisering och programmering\BasketTest\Register.html"
    When I enter "01/01/2000", "Hasse", "Test", "hassetestmail@gmail.com", "asdasd123" and "asdasd123"
    And I check the necessary checkboxes except for terms and conditions
    And I press confirm and join
    Then I get an error with the text "You must confirm that you have read and accepted our Terms and Conditions" displayed