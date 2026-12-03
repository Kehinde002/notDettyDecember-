def second_largest(array):
	largest = array[0]
	second_largest = array[0]
	for index in range(1,len(array)):
		if array[index] > largest:
			largest = array[index]
	
	for second_index in range(1,len(array)):
		if array[second_index] == largest:
			continue
		elif array[second_index] < largest and array[second_index] > second_largest:
			second_largest = array[second_index]
	return second_largest
	

number = [1,2,3,4,5,7,8]
result = second_largest(number)
print(result)

