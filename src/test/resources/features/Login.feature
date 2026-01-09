Feature: Testing Sauce Demo Login Page



  @test123
  Scenario: Successful login
    Given User is on Saucedemo login page
    When User logs in with valid credentials
    Then User should land on home page