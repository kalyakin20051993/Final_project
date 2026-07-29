Feature: Ads

  Scenario: Create ad
    Given authorized user
    When user creates ad
    Then ad is displayed

  Scenario: Edit ad
    Given user has ad
    When user edits ad
    Then changes are saved

  Scenario: Delete ad
    Given user has ad
    When user deletes ad
    Then ad disappears