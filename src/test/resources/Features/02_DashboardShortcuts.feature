@RegressionTest
Feature: Dashboard shortcut links 
Scenario: Verify the dashhbaord shortcut links 

Given VIA dashaboard page is appearing
Then Shortcut links should be appeared

When user click on Wifi Settings link
Then Network setting page should be redirect With WIFI selected

When user click on Firmware Upgrade link
Then Firmware Upgrade page should be redirect

When user click on Edit Active Screen editor link
Then VIA Screen editor page should be redirect

When user click on Edit Room name link
Then VIA settings page should be redirect with edit room name

When user click on Change Host name link
Then Network setting page should be redirect with Lan page information

When user click on NTP & Date/Time link
Then VIA settings page should be redirect with Date & time

When user click on Add Miracast / Airplay link
Then VIA settings page should be redirect with Miracast

When user click on Audio Settings link
Then VIA Settings page should be redirect with audio