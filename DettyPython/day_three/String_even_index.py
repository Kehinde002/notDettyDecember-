def find_even_index(list):
	for index in range(len(list)):
		character = word[index]
		if character == ' ':
			continue
		if index % 2 == 0:
			print(character)
	
sentence = "i am exhausted but i will keep going"
find_even_index(sentence);
