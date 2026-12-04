def is_unique(number):
	count = 0
	for index in range(len(number)):
		is_seen = False
		for second_index in range(0,index):
			if number[index] == number[second_index]:
				is_seen = True
				break
		if not is_seen:
			count +=1
		
	unique = []
	for unique_index in range(len(number)):
		is_seen = False
		for another_index in range(unique_index):
			if number[unique_index] == number[another_index]:
				is_seen = True
				break
		if not is_seen:
			unique.append(number[unique_index])
			
	return unique
	
numbers = [1, 2, 2, 4, 4, 5, 6]
result = is_unique(numbers)
print(result)

