const findEvenIndexCharacter = (word)=>{
		for(let index = 0; index < word.length ; index ++){
				if(word.charAt(index) == ' '){
				  continue;
				}
				if(index % 2 == 0){
				  console.log(word.charAt(index));
				  }
				
			}
		}
	  
	
	
let sentence = "i am exhausted but i will keep going";
findEvenIndexCharacter(sentence);
	
