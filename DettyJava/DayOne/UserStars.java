import java.util.Scanner;
import java.util.Arrays;

public class UserStars{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	System.out.print("Enter how many times you want to take a number:"); 
	int userInputCount = input.nextInt();
	
	
	
	
	int userInput = 0;
	int count = 0;
	

  int [] newArray = new int[userInputCount];


  while(userInput != 22){
	  System.out.print("Enter a number:");
	  userInput = input.nextInt();
	    if(userInput >= 1 && userInput <=15){
			    newArray[count] = userInput;
			    count++;
		    }
		
		 
			
		      }
		      
		      
		
	   
	      for(int countOne = 0; countOne < count; countOne++){
		      for(int counter = 0; counter < newArray[countOne]; counter++){
		        System.out.print("*");
		      }
		      System.out.println();
		    }
	
	
}
}

