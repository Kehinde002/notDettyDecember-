def even_or_odd(number):
	for index in range(0,len(number)):
	    if number[index] % 2 == 0:
	        number[index] = True
	    else:
	            number[index] = False
	return number
			
values = [1,2,3,4,5]
result = even_or_odd(values)
print(result)
