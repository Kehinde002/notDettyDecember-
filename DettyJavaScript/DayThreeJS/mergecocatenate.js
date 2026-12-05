const sortArray = (array)=>{
		for(let index = 0; index < array.length; index++){
			for(let swappingIndex = index + 1; swappingIndex < array.length; swappingIndex ++){
				if(array[index] > array[swappingIndex]){
					let tempIndex = array[swappingIndex];
					array[swappingIndex] = array[index];
					array[index] = tempIndex;
				
					
				}
			}
		}
		return array;
	}



const cocatenateArray = ( array, arrayTwo) =>{
		let mergeArray = [];
		
		let mergeIndex = 0;
		for(let index = 0; index < array.length; index++){
			mergeArray[mergeIndex] = array[index];
			mergeIndex ++;
		    }
		    
		for(let index = 0; index < arrayTwo.length; index++){
			mergeArray[mergeIndex] = arrayTwo[index];
			mergeIndex ++;
		}
		return mergeArray;
	}
	
	
	
let value = [2,5,3,8,9,1,6];
let number = [1,5,6,8];
let valueSort = sortArray(value);
let numberSort = sortArray(number);
	    
let merge = cocatenateArray(valueSort,numberSort);
	    
console.log(merge);
	

