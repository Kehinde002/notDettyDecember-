user_input = int(input("enter a number"))
count = 0

for divisor in range(1, user_input + 1):
	if user_input % divisor == 0:
		count += 1
	
if count == 2:
	print("its a  prime number")
else:
	print("its not a prime number")
	
	
for number in range(1, user_input + 1):
	count_two = 0
for divisor in range(1, user_input + 1):
    if number % divisor == 0:
        count_two += 1
if count_two == 2:
    print(number , end = "")
	
