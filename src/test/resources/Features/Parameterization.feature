Feature: Study parameterization in cucumber

Scenario: passing parameter from steps

Given I have 9 and 6
When I add them
Then verify if the result is prime

Scenario: passing single parameters
Given I have  single number 67

Scenario: passing String is a parameter

Given I have a name "Sudam"

Scenario: passing data table as parameters

Given I have list of <RTO_Codes>

  |MH|
  |GJ|
  |RJ|
  |DL|
  |MP|
  |CG|
  |TN|
  
  Scenario Outline: Data driven test case demo
  
  Given I have <RTO_Details>
  
  Examples:
  |RTO_Codes|
  |MH|
  |RJ|
  |GJ|
  |CG|
  |DL|      
  |MP|
  |UK|
  