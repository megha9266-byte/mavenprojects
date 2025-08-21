Feature: SauceDemo Login

  Scenario Outline:  login
    Given user opens the SauceDemo website
    When user enters username standard_user "<username>" and password secret_sauce "<password>"
    And user clicks the login button
    
    Examples:
    |username       |password|
    |standard_user  |secret_sauce|
    |user           |user123|
    