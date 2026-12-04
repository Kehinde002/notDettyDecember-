let sum = 0;
let runningSum= 1;

for(let count = 0; count < 100; count++){
	let oldSum = sum;
	sum += runningSum;
	if(sum > 100){
		break;
	}
	runningSum = oldSum;
			
	console.log(sum + " ");
		}
	}
}
