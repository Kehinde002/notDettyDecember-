const  mode = (array)=>{
let highestCount = 0;
let mode = array[0];
for(let  targetIndex = 0; targetIndex < array.length; targetIndex++){
    let count = 0;
    for(let checkIndex = targetIndex  + 1; checkIndex < array.length; checkIndex++){
        if(array[targetIndex] === array[checkIndex]){
             count++;        
            }
        
        }
         if(count > highestCount){
            highestCount = count;
            mode = array[targetIndex];
            }
}
return mode;
}


let numbers = [10,10, 50, 30, 80, 20];
let result = mode(numbers);
console.log(result);
