const  riderPayment = (int successfulDelivery)=>{
	let amountPerParcel = 0;
	let basePay = 5000;
	let rate =	(successfulDelivery/100.0)*100;
	if(rate < 50){
		amountPerParcel = 160;
	}
	else if(rate < 60){
		amountPerParcel = 200;
	}
	else if(rate < 70){
		amountPerParcel = 250;
	}
	else{
		amountPerParcel = 500;
	}
	let ridersPayment = (successfulDelivery * amountPerParcel) + basePay;
	return ridersPayment;
	}
}
