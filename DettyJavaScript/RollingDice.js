

	
	
	
	
	const countTally =(sum , sums, tally)=>{
	
	for(let index = 0; index < sums.length ; index++){
	if(sum === sums[index]){
	
	tally[index] ++;
	}
	
	}
	}
	
	const displayArray = (sums, tally)=>{
	for(let index = 0; index < sums.length ; index++){
		console.log(`${sums[index]}\t${tally[index]}`);
	}
	
	
	}
	
	
	const  sums = [2,3,4,5,6,7,8,9,10,11,12];
	const tally = [0,0,0,0,0,0,0,0,0,0,0];
	
	let die1 = 0;
	let die2 = 0;
	let sum = 0;
	for(let roll = 0; roll < 36_000_000; roll++){
	die1 = Math.floor(Math.random() * 6) + 1;
	die2 = Math.floor(Math.random() * 6) + 1;
	sum = die1 + die2;
	countTally(sum,sums,tally);
	
	}
	displayArray(sums,tally);
	
	
	



