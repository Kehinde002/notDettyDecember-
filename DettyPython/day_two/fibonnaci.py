sum = 0;
running_sum= 1;

for count in range(len(1,100)):
	old_sum = sum
	sum += running_sum
	if sum > 100:
		break
	running_sum = old_sum
	
	print(sum)

