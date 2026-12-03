import java.util.Scanner;

public class guessGame{
  public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	boolean flag = false;
	int secretNumber = 8;
	  while(flag == false){
	    System.out.println("Guess the number: ");
	    int userInput = input.nextInt();
	    if(userInput == secretNumber){
		      flag = true;
		      System.out.println("Youve guess the number right");
		      break;
	      }
	    else if(userInput < secretNumber){
		      System.out.println("Youre almost there but your guess is to low");
	      }
	    else if(userInput > secretNumber){
		      System.out.println("Youre almost there but your guess is to high");
	    }
	
	
}
}
}
