def rider_payment(successful_delivery):
	amount_percel = 0
	base_pay = 5000
	rate = (successfulDelivery/100)*100
	if rate < 50:
		amount_percel = 160
	elif rate < 60:
		amount_percel = 200
	elif rate < 70:
		amount_percel = 250
	else:
		amount_percel = 500
		
	rider_payment = (succesful_delivery * amount_percel) + base_pay
	return rider_payment
	
		
