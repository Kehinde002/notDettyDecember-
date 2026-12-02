def uppercase(name):
	result = ""
	small_letters = "abcdefghijklmnopqrstuvwxyz"
	capital_letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
	for index in range(len(name)):
		seen = False
		for small_index in range(len(small_letters)):
			if name[index] == small_letters[small_index]:
				seen = True
				result = result + capital_letters[small_index]
				break;
		if seen == False:
			result = result + name[index]
		
	return result
	
word = "The lord is Good"
output = uppercase(word)
print(output)
		
	
