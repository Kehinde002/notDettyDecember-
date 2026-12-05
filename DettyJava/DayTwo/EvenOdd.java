import java.util.Arrays;
public class EvenOdd{
	public static void main(String[] args){
		int [] values = {1,2,3,4,5};
		boolean[] result = EvenOrOdd(values);
		System.out.print(Arrays.toString(result));
	}



	public static boolean [] EvenOrOdd(int [] array){
	boolean [] newArray = new boolean[array.length];
		for(int index = 0; index < array.length; index++){
			if(array[index] % 2 == 0){
				newArray[index] = true;
			}
			else{
				newArray[index] = false;
			}
			}
		return newArray;
		}
	}

