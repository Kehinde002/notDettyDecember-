const pizzaOrder = ( peopleCount,pizzaType)=>{
		let pizzaSlices = 0;
		let pricePerBox = 0;
		
		if(pizzaType.equalsIgnoreCase("Sapa size")){
			pizzaSlices = 4;
			pricePerBox = 2500;
			}
		else if(pizzaType.equalsIgnoreCase("Small Money")){
			pizzaSlices = 6;
			pricePerBox = 2900;
		}
		else if(pizzaType.equalsIgnoreCase("Big boys")){
			pizzaSlices = 8;
			pricePerBox = 4000;
		}
		else if(pizzaType.equalsIgnoreCase("Odogwu")){
			pizzaSlices = 12;
			pricePerBox = 5200;
		}

		let BoxesCount = (peopleCount + pizzaSlices - 1) / pizzaSlices
		let slicesLeft = (pizzaSlices * BoxesCount) - peopleCount;
		let price = pricePerBox * BoxesCount;
		
		console.log("Number of boxes of Pizza to buy : " + BoxesCount);
		console.log("Number of slices left over serving : "+ slicesLeft);
		console.log("price: N" +  price);
		return price;
	}
}
