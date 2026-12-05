const EvenOrOdd = (array)=>{
	const newArray = [];
	for(let index = 0; index < array.length; index++){
		if(array[index] % 2 == 0){
			newArray[index] = true;
		}
		else{
			newArray[index] = false;
		}
	}
		
	return newArray;
		}

let values = [1,2,3,4,5];
let result = EvenOrOdd(values);
console.log(result);
