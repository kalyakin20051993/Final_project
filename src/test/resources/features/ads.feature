Feature: Ads

  Scenario: Create ad in category
    Given authorized user
    When user creates ad
    Then ad is displayed

  Scenario: Edit own ad
    Given user has ad
    When user edits ad
    Then changes are saved

  Scenario: Delete own ad
    Given user has ad
    When user deletes ad
    Then ad disappears
