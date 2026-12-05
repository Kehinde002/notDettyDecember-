import java.util.Arrays;

public class MergeCocatenate{
	public static void main(String[] args){
	int [] value = {2,5,3,8,9,1,6};
	int [] number = {1,5,6,8};
	int[] valueSort	 = sortArray(value);
	int[] numberSort = sortArray(number);
	int [] merge = cocatenateArray(valueSort,numberSort);
	System.out.print(Arrays.toString(merge));
	
	
	}



	public static int [] sortArray(int [] array){
		for(int index = 0; index < array.length; index++){
			for(int swappingIndex = index + 1; swappingIndex < array.length; swappingIndex ++){
				if(array[index] > array[swappingIndex]){
					int tempIndex = array[swappingIndex];
					array[swappingIndex] = array[index];
					array[index] = tempIndex;
				
					
				}
			}
		}
		return array;
	}



	public static int [] cocatenateArray(int [] array, int [] arrayTwo){
		int [] mergeArray = new int[array.length + arrayTwo.length];
		int mergeIndex = 0;
		for(int index = 0; index < array.length; index++){
			mergeArray[mergeIndex] = array[index];
			mergeIndex ++;
		}
		for(int index = 0; index < arrayTwo.length; index++){
			mergeArray[mergeIndex] = arrayTwo[index];
			mergeIndex ++;
		}
		return mergeArray;
	}
}
