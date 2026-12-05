public class FindIndex{
	public static void main(String [] args){
		int [] number = {1,5,6,8};
		int result = bringIndex(number,6);
		System.out.print(result);
	}

	public static int bringIndex(int[] array , int target){
		for(int indexPointer = 1; indexPointer < array.length; indexPointer++){
			if(array[indexPointer] == target){
				return indexPointer;
				}
			}
			return -1;
		}
	}

