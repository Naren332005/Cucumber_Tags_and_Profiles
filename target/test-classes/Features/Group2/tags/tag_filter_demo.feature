@group2
Feature: Tag filtering and profile-based execution demo

  @smoke @dev
  Scenario: Smoke login title check
    Given I open the login page for tags demo
    Then the page title should be "The Internet"

  @regression @qa
  Scenario: Regression dropdown title check
    Given I open the dropdown page for tags demo
    Then the page title should be "The Internet"

  @smoke @regression
  Scenario: Shared scenario visible in smoke and regression
    Given I open the checkboxes page for tags demo
    Then the page title should be "The Internet"

  @ignore
  Scenario: This scenario should be skipped by default
    Given I open the login page for tags demo
    Then the page title should be "The Internet"