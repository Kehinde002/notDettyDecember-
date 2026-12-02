user_input = 0
count = 0
new_list = []

while(user_input != 22):
	user_input = int(input("Enter a number"))
	if user_input >= 1 and user_input <=15:
		new_list.append(user_input)
		count +=1
		
		
for index in range(count):
	for counter in range(new_list[index]):
		print("*", end="")
	print()
	
