const secondLargest = ( array)=>{
		let largest = array[0];
		let secondLargest = array[0];
		for(let index = 1; index < array.length; index++){
			if(array[index] > largest){
				largest = array[index];
			}
		}
		for(let secondIndex = 0; secondIndex < array.length; secondIndex++){
			if(array[secondIndex] == largest){
				continue;
			}
			else if (array[secondIndex] < largest && array[secondIndex] >  secondLargest){
				secondLargest = array[secondIndex];
				}
				
		}
		return secondLargest;
	}
	

const number = [1,2,3,4,5,7,8];
let result = secondLargest(number);
console.log(result);
	
