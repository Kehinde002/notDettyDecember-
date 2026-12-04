def is_count(sentence):
	letter_count = 0
	long_word_count = 0
	
	for index in range(len(sentence)):
		character = sentence[index]
		if character == ' ':
			if letter_count > 5:
				long_word_count += 1
			letter_count = 0
		else:
			letter_count += 1
			
		if letter_count > 5:
			long_word_count += 1
	
	return long_word_count
	
word = "Every day there is task about Programming and we will survive"
result = is_count(word)
print(result)
	
