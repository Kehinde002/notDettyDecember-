flag = False
secret_number = 8
while(flag == False):
	user_input = int(input("Guess the number"))
	if user_input == secret_number:
		flag = True
		print("Youve guess the number right")
		break
	elif user_input < secret_number:
		print("Youre almost there but your guess is to low")
	elif user_input > secret_number:
		print("Youre almost there but your guess is to high")
			
		
