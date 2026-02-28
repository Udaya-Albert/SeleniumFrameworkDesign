Feature: Purchasee the order from Ecoomerce website
	I want to use this template for my feature file
	
	Background:
	Given I landed on Ecommerce Page
	
	Scenario Outline:Positive test of purchasing the order
	Given Logged in with username <name> and <password>
	When I add the <productName> to cart
	And checkout <productName> and submit the order
	Then "Thankyou for the order." message is displayed on ConfirmationPage
	
	Examples:
		|name                     | password       | productName |
		|udayaalbert@gmail.com    | Mytesting3@    | ZARA COAT 3 |
