def reverse(array):
	left = 0
	right = array[-1]
	while left < right:
		temp_value = array[left]
		array[left] = array[right]
		array[right] = temp_value
		left += 1
		right -= 1
	
	return array
	
numbers = [1, 3, 4,6,2,3,5]
result = reverse(numbers);
print(result)
