public class NegativeArrayElement{
	public static void main(String[] args){
		int [] number = {1,4,0,2,-3,8,-4,8,-5};
		int result = negativeElement(number);
		System.out.print(result);
	}

	public static int negativeElement(int [] array){
		int count = 0;
		for(int index = 0; index < array.length; index++){
			if(array[index] < 0){
				count++;
			}
		}
		return count;
	}
}
