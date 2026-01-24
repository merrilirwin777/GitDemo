Feature: Login page Automation of swagLabs website 


Scenario: Verify login is successful with all valid credentials
Given User is on login page
When User enters valid "<username>" and "<password>" And Clicks on Login button
Then User should be navigated to home page


Examples:
| username | password |
| standard_user | secret_sauce |
| locked_out_user | secret_sauce |
| problem_user | secret_sauce |
| performance_glitch_user | secret_sauce |
| error_user | secret_sauce |
| visual_user | secret_sauce |


Scenario: Verify login is successful with valid credentials
Given User is on login page
When User enters valid username and password And Clicks on Login button
Then User should be navigated to home page