const negativeElement = (array)=>{
		let count = 0;
		for(let index = 0; index < array.length; index++){
			if(array[index] < 0){
				count++;
			}
		}
		return count;
	}


const number = [1,4,0,2,-3,8,-4,8,-5];
let result = negativeElement(number);
console.log(result);
