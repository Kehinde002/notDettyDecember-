days_array = ["first", "second", "third", "fourth","fifth","sixth","seventh","eighth","ninth","tenth","eleventh","twelfth"]

verses_array = ["A partridge in a pear tree","Two turtle doves ","Three french hens","Four calling birds","Five golden rings","Six geese a-laying","Seven swans a-swimming","Eight maids a-milking","Nine ladies dancing","Ten lords a-leaping","Eleven pipers piping","Twelve drummers drumming"]


for index in range(0,len(days_array) ,1):
	print("On the " + days_array[index] + " day of Christmas my true love sent to me")
	for second_index in range(index,1,-1):
		if second_index == 0 and index > 0:
			print(("And " + verses_array[second_index]))
		else:
			print(verses_array[second_index])
	print()
