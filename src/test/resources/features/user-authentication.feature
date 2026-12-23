@authentication
Feature: Customer registration and authentication
  As a customer
  I want to create an account and authenticate
  So that I can access my account

  Background:
    Given the customer is on the product store page

  @TestCase_1 @Smoke
  Scenario: Access the product store page
    Then the page should be displayed

  @TestCase_2
  Scenario: Register a new customer
    When the customer registers a new unique account
    Then the system displays the alert "Sign up successful."

  @TestCase_3
  Scenario: Authenticate an existing customer
    Given the customer has a newly registered account
    When the customer logs in using the registered account
    Then the username is displayed in the authenticated header

  @TestCase_4
  Scenario: Reject an invalid password
    Given the customer has a newly registered account
    When the customer logs in with an incorrect password
    Then the system displays the alert "Wrong password."

  @TestCase_5
  Scenario: Reject an unregistered account
    When the customer logs in using a unique unregistered account
    Then the system displays the alert "User does not exist."
