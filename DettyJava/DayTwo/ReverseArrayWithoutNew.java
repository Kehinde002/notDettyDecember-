import java.util.Arrays;
public class ReverseArrayWithoutNew{
	public static void main(String[] args){
	int [] numbers = {1, 3, 4,6,2,3,5};
	int [] result = reverse(numbers);
	System.out.print(Arrays.toString(result));
	}

	public static int[] reverse(int [] array){
	int left = 0;
	int right = array.length-1;
		while(left < right){
		int tempValue = array[left];
		array[left] = array[right];
		array[right] = tempValue;
		left++;
		right--;
		}
		return array;
		
		
		}
	}

