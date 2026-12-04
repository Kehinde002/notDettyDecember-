public class Fibonnaci{
	public static void main(String[] args){
		int sum = 0;
		int runningSum= 1;

		for(int count = 0; count < 100; count++){
			int oldSum = sum;
			sum += runningSum;
			runningSum = oldSum;
			 System.out.print(sum + " ");
		}
	}
}
