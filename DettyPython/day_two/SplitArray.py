def is_split(word):
	count = 0
	for index in(len(word)):
		if word[index] == ' ':
			count += 1
			
	result = []
	each_word = ""
	second_index = 0
	
	for another_index in range(len(word)):
		if word[another_index] == ' ':	
			result[second_index] = each_word
			each_word = ""
			second_index += 1
			continue
		
		else:
			each_word += word[anotherIndex]
		
		result[secondIndex] = each_word
		
	return result
			
sentence = "I love Programming"
result = isSplit(sentence)
print(result)	

	
