import random
def count_tally(sum_dice, sums,tally):
	for index in range(0,len(sums)):
		if sum_dice == sums[index]:
			tally[index] += 1
			
			
			
			

def display_list(sums,tally):
	for index in range(0,len(sums)):
		print(f"{sums[index]}\t{tally[index]}")
		
		
		
		
		
sums = [2,3,4,5,6,7,8,9,10,11,12]
tally = [0,0,0,0,0,0,0,0,0,0,0]

die1 = 0
die2 = 0
sum_dice = 0

for index in range(0,36_000_000):
	die1 = random.randint(1,6)
	die2 = random.randint(1,6)
	sum_dice = die1 + die2
	count_tally(sum_dice,sums,tally)
	
	
display_list(sums,tally)
	
