def pizza_order(people,pizza_type):
	pizza_slices = 0
	price_box = 0
	rate = (successfulDelivery/100)*100
	if pizza_type == "Sapa size":
		pizza_slices = 4
		price_box = 2500
	elif pizza_type == "Small Money":
		pizza_slices = 6
		price_box = 2900
	elif pizza_type == "Big boys":
		pizza_slices = 8
		price_box = 4000
	elif pizza_type == "Odogwu":,
		pizza_slices = 12
		price_box = 5200
		
	boxes_count = (people + pizza_slices - 1) / pizza_slices
	slices_left = (pizza_slices * boxes_count) - people
	price = price_per_Box * boxes_count
		
	print("Number of boxes of Pizza to buy : " , boxes_count);
	print("Number of slices left over serving : ", slices_left);
	console.log("price: N"   ,);
	return price;
