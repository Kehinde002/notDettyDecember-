const isSplit=(String word)=>{
	  let count = 0;
		for(let index = 0; index< word.length(); index++){
		 
			if(word.charAt(index) == ' '){
			count ++;
			}
		}
		result = [];
		 let eachWord = "";
		 let secondIndex = 0;
		
		
		for(let anotherIndex = 0; anotherIndex< word.length(); anotherIndex++){	
		if (word.charAt(anotherIndex) == ' '){
		  result[secondIndex] = eachWord;
		  eachWord = "";
		  secondIndex ++;
				continue;
			}
		else{
		eachWord += word.charAt(anotherIndex);
		}
		result[secondIndex] = eachWord;
		}		
			return result;
		}
	
  let sentence = "I love Programming";
  let result = isSplit(sentence);
  console.log(result);
