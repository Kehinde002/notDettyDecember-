public class DivisibleByFive{
  public static void main(String[] args){
  
	int divisor = 5;
	int sum = 0;
	for(int number = 1; number < 100; number++){
		if(number % divisor == 0){
			sum += number;
		}
	}
	System.out.print("Total sum: " + sum);
	
}
}
