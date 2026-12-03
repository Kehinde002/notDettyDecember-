const trueLove = (malePetal, femalePetal)=>{
		if(malePetal % 2 == 0 && femalePetal % 2 != 0){
			return true;
		}
		else{
			return false;
		}
		}

let malePetalCount = 4;
let femalePetalCount = 5;
let result = trueLove(malePetalCount,femalePetalCount);
console.log(result);
