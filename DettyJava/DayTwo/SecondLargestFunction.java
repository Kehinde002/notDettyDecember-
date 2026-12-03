public class SecondLargestFunction{
	public static void main(String[] args){
		int [] number = {1,2,3,4,5,7,8};
		int result = secondLargest(number);
		System.out.print(result);
	}
	public static int secondLargest(int [] array){
		int largest = array[0];
		int secondLargest = array[0];
		for(int index = 1; index < array.length; index++){
			if(array[index] > largest){
				largest = array[index];
			}
		}
		for(int secondIndex = 0; secondIndex < array.length; secondIndex++){
			if(array[secondIndex] == largest){
				continue;
			}
			else if (array[secondIndex] < largest && array[secondIndex] >  secondLargest){
				secondLargest = array[secondIndex];
				}
				
		}
		return secondLargest;
	}
	}
