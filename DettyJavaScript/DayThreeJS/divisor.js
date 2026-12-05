let divisor = 5;
let sum = 0;
	for(let number = 1; number < 100; number++){
		if(number % divisor == 0){
			sum += number;
		}
	}
	console.log("Total sum: " + sum);
	
}
}
