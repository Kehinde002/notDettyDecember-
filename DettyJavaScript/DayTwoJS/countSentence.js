const isCount = ( sentence) =>{
	let letterCount = 0;
	let longWordCount = 0;
	
	for(let index =0; index < sentence.length(); index++){
	 let character = sentence.charAt(index);
	 if(character == ' '){
	 	if(letterCount > 5){
		longWordCount++;
	 	}
	 	letterCount = 0;
	 }
	 else{
	 	letterCount++;
	 }
	 }
	if(letterCount > 5){
		longWordCount++;
	}
	return longWordCount;
}


let word = "Every day there is task about Programming and we will survive";
let result = isCount(word);
console.log(result);
