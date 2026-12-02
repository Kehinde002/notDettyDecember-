const uppercase = (sentence) => {
	let result = "";
	const smallLetters = ['a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'];
	const capitalLetters = ['A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'];
	

	for(let index = 0; index < sentence.length; index++){
	  let seen = false;
	  for(let smallIndex = 0; smallIndex < smallLetters.length; smallIndex++){
			if(sentence.charAt(index) === smallLetters[smallIndex]){
				seen = true;
				result = result + capitalLetters[smallIndex];
				break;
				}
				}
				if(seen === false){
					result = result + sentence.charAt(index);
				
			}
	}
	return result;
}

let name = "The lord is Good";
let result = uppercase(name);
console.log(result);
