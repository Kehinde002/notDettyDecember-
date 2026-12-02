const prompt = require("prompt-sync")({sigint: true})
	
	 
	
	
	let star = "";
	let userInput = 0;
	let count = 0;

  	const newArray = [];


  while(userInput != 22){
	  userInput = Number(prompt("Enter a number:"));
	    if(userInput >= 1 && userInput <=15){
			    newArray[count] = userInput;
			    count++;
		    }
		
		 
			
		      }
		
	   
	      for(let countOne = 0; countOne < count; countOne++){
		      for(let counter = 0; counter < newArray[countOne]; counter++){
		        star += "*";
		      }
		     	star += "/n";
		    }
	
    console.log(star);	

