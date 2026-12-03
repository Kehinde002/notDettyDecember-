const prompt = require("prompt-sync")({sigint: true})



		console.log("Enter a number : ");
		let userInput = Number(prompt());
		let count = 0;
		
	
		for(let divisor = 1; divisor <= userInput; divisor++){
			 if(userInput % divisor == 0){
			 	count++;
			 	}
		}
		if(count == 2){
			    console.log(" is a prime number");
			    
			  }
		else{
		    console.log(" is not a prime number");
		}
		
		
		
		
		for(let number = 1; number <= userInput; number++){
		  let countTwo = 0;
		for(let divisorTwo = 1; divisorTwo <= userInput; divisorTwo++){
			if(number % divisorTwo == 0){
				  countTwo++;
			}
		  }
		
		if(countTwo == 2){
			console.log(number + " ");
		}
		}


