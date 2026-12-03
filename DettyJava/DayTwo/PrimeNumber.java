import java.util.Scanner;

public class PrimeNumber{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int userInput = input.nextInt();
		int count = 0;
		
	
		for(int divisor = 1; divisor <= userInput; divisor++){
			 if(userInput % divisor == 0){
			 	count++;
			 	}
		}
		if(count == 2){
			    System.out.print(" is a prime number");
			    
			  }
		else{
		    System.out.print(" is not a prime number");
		}
		
		
		
		
		for(int number = 1; number <= userInput; number++){
		  int countTwo = 0;
		for(int divisorTwo = 1; divisorTwo <= userInput; divisorTwo++){
			if(number % divisorTwo == 0){
				  countTwo++;
			}
		  }
		
		if(countTwo == 2){
			System.out.print(number + " ");
		}
		}
		}
			 
			
		
	}


