
	let daysArray = ["first", "second", "third", "fourth","fifth","sixth","seventh","eighth","ninth","tenth","eleventh","twelfth"];
	let versesArray= ["A partridge in a pear tree","Two turtle doves ","Three french hens","Four calling birds","Five golden rings","Six geese a-laying","Seven swans a-swimming","Eight maids a-milking","Nine ladies dancing","Ten lords a-leaping","Eleven pipers piping","Twelve drummers drumming"];
	
	for(let index = 0; index < daysArray.length; index++){
		console.log("On the " + daysArray[index] + " day of Christmas my true love sent to me");
		for(let secondIndex = index; secondIndex >=0; secondIndex--){
		if(secondIndex == 0 && index > 0){
			 console.log("And " + versesArray[secondIndex]);
		}
		else{
		console.log(versesArray[secondIndex]);
		}
		
		
		
		
		
}
console.log();
	
	
	
	
	}
	
	
	
	
	
	
	














































