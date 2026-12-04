const isUnique = (int [] number)=>{
	let count = 0;
		for(let index = 0; index < number.length; index++){
		  let isSeen = false;
		  for(let secondIndex = 0; secondIndex < index; secondIndex++){
			  if(number[index] == number[secondIndex]){
				  isSeen = true;
				  break;
			}
		}
		if(!isSeen){
			count++;
			}
		
		}
	let unique = [];
	let uniqueIndexTrack = 0;
	for(let uniqueIndex = 0; uniqueIndex < number.length; uniqueIndex++){
	  let isSeen = false;
	for(let anotherIndex = 0; anotherIndex < uniqueIndex; anotherIndex++){
		if(number[uniqueIndexTrack] == number[anotherIndex]){
			isSeen = true;
			break;
		}
		}
	
		if(!isSeen){
			unique[uniqueIndex] = number[uniqueIndex];
			uniqueIndexTrack ++;
			
		}
		}
	return unique;
	}
			
let numbers = [ 1,2,2,4,4,5,6];
let result = isUnique(numbers);
sconsole.log(result);		
			
				
			}




