const prompt = require("prompt-sync")({sigint: true})


		let balance = 1000;
		let running = true;
		let userInput = 0;
		let userChoice = 0;
				let mainMenu = `
		ATM MENU FUNCTION
 
		1. Deposit
		2. Withdraw
		3. Check Balance
		99. Exit
		
		Pick a number:
		`;
		
		while(running == true){
			console.log(mainMenu);
			userInput = Number(prompt());
			switch(userInput){
			case 1: console.log("Enter an amount: ");
				userChoice = Number(prompt());
				balance += userChoice;
				console.log("Your new balance is " + balance);
				break;
			case 2:
				console.log("Enter an amount: ");
				userChoice = Number(prompt());
				if(userChoice > balance){
					console.log("you dont have enough money to withdraw");
				}
				else{
				balance -= userChoice;
				console.log("Your new balance is " + balance);
				}
				break;
			case 3:
				console.log("checking balance......");
				console.log("balance : " + balance);
				break;
			case 99:
				console.log("Thank you for using ATM");
				running = false;
				break;
			default:console.log("Invalid Number");
				break;
				}
			}
				
				
			

