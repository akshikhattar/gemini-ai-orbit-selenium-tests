Feature: Gemini AI Orbit Login Validation

Background:
  Given user is on login page

Scenario: Successful login
  When user enters valid username and valid password
  Then login is successful

Scenario: Username contains digits
  When user enters invalid username and valid password
  Then username validation error shown

Scenario: Password too short
  When user enters valid username and short password
  Then password validation error shown

Scenario: Password without number
  When user enters valid username and password without number
  Then password validation error shown
