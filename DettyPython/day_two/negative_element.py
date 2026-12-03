def negative_element(array):
	count = 0
	for index in range(1,len(array)):
		if array[index] < 0:
			count += 1
			
	return count
	

number = [1,4,0,2,-3,8,-4,8,-5]
result = negative_element(number)
print(result)
