Feature: User registration and authentication.

  Background:
    Given The user is in the application

  @CasoPrueba
  Scenario: Carry out process registration and authentication
    When The user completes the registration process
    Then The application shows you a welcome
    When The user authenticates with their new username
    Then The application shows you accounts overview