Feature: Authentication

  Scenario: Successful registration
    Given unique user is created via API
    When user registers in UI
    Then user is logged in

  Scenario: Duplicate registration
    Given existing user
    When user tries to register again
    Then error message is shown

  Scenario: Login
    Given existing user
    When user logs in
    Then user is authorized