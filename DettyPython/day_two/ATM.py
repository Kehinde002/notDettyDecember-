balance = 1000
running = True
user_input = 0
user_choice = 0

main_menu = """
ATM MENU FUNCTION
 
1. Deposit
2. Withdraw
3. Check Balance
99. Exit
		
Pick a number: 
"""

while(running == True):
	print(main_menu)
	user_input = int(input(main_menu))
	match user_input:
		case 1:
			user_choice = int(input("Enter an amount: "))
			balance += user_choice
			print(f"your new balance is {balance}")
		case 2:
			user_choice = int(input("Enter an amount: "))
			if user_choice > balance:
				print("You don't have enough money to withdraw")
			else:
				balance -= user_choice
				print(f"Your new balance is {balance}")
		case 3:
			print("checking balance.....")
			print(f"your balance is {balance}")
		case 99:
			print("Thank you for using ATM")
			running = False
		case _:
			print("invalid number")
	
