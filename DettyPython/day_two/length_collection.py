def length_collection(words):
	new_words = []
	for word in words:
		if len(word) == 0:
			continue
		else:
			new_words.append(len(word))
	return new_words
	
letter = ["apple","basket","sand",""]
result = length_collection(letter)
print(result)
		
		
