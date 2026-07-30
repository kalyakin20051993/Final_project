Feature: Authentication

  Scenario: Successful registration with unique email
    Given a visitor with unique registration data
    When user registers in UI
    Then user is logged in

  Scenario: Duplicate registration
    Given an existing user created via API
    When user tries to register again
    Then duplicate registration error is shown

  Scenario: Login as previously registered user
    Given an existing user created via API
    When user logs in
    Then user is authorized
