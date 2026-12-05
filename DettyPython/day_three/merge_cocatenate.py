def sort(list):
	length = len(list)
	for index in range(len(list)):
		for swapping_index in range(length -1, index,-1):
			if list[index] > list[swapping_index]:
				list[index],list[swapping_index] = list[swapping_index], list[index]
	
	return list;
	
def cocatenate(list1,list2):
	merge_list = []
	for index in range(len(list1)):
		merge_list.append(list1[index])
	for index in range(len(list2)):
		merge_list.append(list2[index])
	
	
	return merge_list




nums = [1, 2, 3, 4, 5, 6]
nums2 = [2,2,5,7]
sorted_nums = sort(nums)
sorted_nums2= sort(nums2)
result = cocatenate(sorted_nums,sorted_nums2)
print(result)
				
