#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Contain
#Background: List of steps run before each of the scenarioser for s table
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template
Feature: Search ,Product
  I want to use this template for my feature file

  Scenario: Verify the functionality of Search
    Given launch an chrome browser
    And navigate to flipkart site
    When search "Mobile" in search field
    And submit the data
    Then validated mobile has been search by checking pagetitle
    And close chrome browser.

  Scenario: Verify the functionality of Product
    Given launch an chrome browser
    And navigate to flipkart site
    When search "Mobile" in search field
    And submit the data
    And click on first product
    Then validated add to cart button in product pagetitle
    And close chrome browser.
