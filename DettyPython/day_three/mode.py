def  mode(array):
	highest_count = 0
	mode = array[0]
	for index in range(len(array)):
		count = 0
		for another_index  in range(index + 1,len(array)):
			if array[index] == array[another_index]:
				count +=1
			if count > highest_count:
				highest_count = count
				mode = array[index]
				
	return mode
		
numbers = [10,10, 50, 30, 80, 20]
result = mode(numbers)
print(result)
