def find_index(array,target):
	for indexPointer in range(len(array)):
		if array[indexPointer] == target:
			return indexPointer
		
	return -1
	
number = [1,5,6,8];
result = find_index(number,6);
print(result);
