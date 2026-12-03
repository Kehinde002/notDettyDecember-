def true_love(male_petal, female_petal):
	if male_petal % 2 == 0 and female_petal % 2 != 0:
		return True;
	else:
		return False;
		
		
male_petal_count = 4;
female_petal_count = 5;
result = true_love(male_petal_count,female_petal_count)
print(result)
