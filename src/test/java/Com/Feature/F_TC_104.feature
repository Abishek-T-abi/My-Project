Feature: To verify the hotel booking payemt gateway page

Scenario:
And the user naviagte to the payment gateway page
Then the user enter the first name as "First name"
And the user enter Last name as "Last name"
Then the user enter the billing address as "Billing addresss"
And the user enter the credit card number as "1234567890123456"
Then the user select the card type 
And the user select the expiry month 
Then the user select the expiry year
And the user enter the CVV number as "1234"
Then the user click the Book now button
And the user verify that the hotel book sucessfully 
Then the user click the Logout button
