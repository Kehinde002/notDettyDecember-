const reverse = ( array)=>{
	let left = 0;
	let right = array.length-1;
		while(left < right){
		let tempValue = array[left];
		array[left] = array[right];
		array[right] = tempValue;
		left++;
		right--;
		}
		return array;
		
		
		}

let numbers = [1, 3, 4,6,2,3,5];
let result = reverse(numbers);
console.log(result);
