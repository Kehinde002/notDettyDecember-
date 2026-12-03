const prompt = require("prompt-sync")({sigint: true})


let flag = false;
let secretNumber = 8;
	  while(flag == false){
	    console.log("Guess the number: ");
	    let userInput = Number(prompt());
	    if(userInput == secretNumber){
		      flag = true;
		      console.log("Youve guess the number right");
		      break;
	      }
	    else if(userInput < secretNumber){
		      console.log("Youre almost there but your guess is to low");
	      }
	    else if(userInput > secretNumber){
		      console.log("Youre almost there but your guess is to high");
	    }
	
	
}

