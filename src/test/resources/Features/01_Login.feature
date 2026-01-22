@SanityTest
Feature: Test the login functionality of VIA
@RegressionTest
Scenario Outline: Login with credantials

Given VIA login page is appearing
And user click on manage configuration setting for login
When user enter "<username>" and "<password>"
And click on login button
Then VIA Dashboard page should be appeared

Examples:
| username | password  |
| su       | supass    |
#| vivek    | supass    |
#|vivek     | Vivek@1234|
#|final     | news      |
#|four      | four      |

