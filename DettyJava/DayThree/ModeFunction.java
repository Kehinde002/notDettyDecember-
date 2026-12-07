public class ModeFunction{
	public static void main(String[] args){
		int [] numbers = {10,10, 50, 30, 80, 20};
		int result = mode(numbers)
		System.out.print(result);
	}
public static int mode(array){
int highestCount = 0;
int mode = array[0];
for(int  targetIndex = 0; targetIndex < array.length; targetIndex++){
    int count = 0;
    for(int checkIndex = targetIndex  + 1; checkIndex < array.length; checkIndex++){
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
}
