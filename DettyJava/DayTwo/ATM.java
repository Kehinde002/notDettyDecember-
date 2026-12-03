import java.util.Scanner;
public class ATM{
	public static void main(String[] args){
		int balance = 1000;
		boolean running = true;
		Scanner input = new Scanner(System.in);
		int userInput = 0;
		int userChoice = 0;
				String mainMenu = """
		ATM MENU FUNCTION
 
		1. Deposit
		2. Withdraw
		3. Check Balance
		99. Exit
		
		Pick a number:
		""";
		
		while(running == true){
			System.out.println(mainMenu);
			userInput = input.nextInt();
			switch(userInput){
			case 1: System.out.print("Enter an amount: ");
				userChoice = input.nextInt();
				balance += userChoice;
				System.out.print("Your new balance is " + balance);
				break;
			case 2:
				System.out.print("Enter an amount: ");
				userChoice = input.nextInt();
				if(userChoice > balance){
					System.out.print("you dont have enough money to withdraw");
				}
				else{
				balance -= userChoice;
				System.out.print("Your new balance is " + balance);
				}
				break;
			case 3:
				System.out.print("checking balance......");
				System.out.print("balance : " + balance);
				break;
			case 99:
				System.out.print("Thank you for using ATM");
				running = false;
				break;
			default:System.out.println("Invalid Number");
				break;
				}
			}
				
				
			
			
	}
	}
