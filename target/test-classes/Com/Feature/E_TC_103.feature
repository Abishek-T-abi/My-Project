Feature: To verify whether locations in Select Hotel page are displayed according to the location selected in Search Hotel 

Scenario:
And the user select location as Sydney
Then the user select the hotel as Hotel Sunshine
And the user select room type as standard
Then the user select no of rooms as 1
And the user enter check-in date as "12/02/2025"
Then the user enter check-out date as "17/02/2025"
And the user click the Search button
Then the user  Verify that user able to navigate to next page