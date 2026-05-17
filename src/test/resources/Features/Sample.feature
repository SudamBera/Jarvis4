Feature: Send OTP to the user for the sake of registration to the app

Scenario: Verify error message when user enter a invalid phone number

Given browser is opened and url is launched completely

When user enters invalid phone number
Then user should get error message
 