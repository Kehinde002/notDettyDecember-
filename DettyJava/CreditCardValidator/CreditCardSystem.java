import java.util.Scanner;

public class CreditCardSystem{
	public static void main(String[] args){
		String menu = " WELCOME TO CREDIT BANK SYSTEM";
		System.out.print(menu);
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a your Credit Card Number : ");
		long userInput = input.nextLong();
		boolean validity = CreditCardValidator.isValid(userInput);
		String checkIfCreditCard = CreditCardValidator.isCreditNumber(userInput);
		System.out.print(checkIfCreditCard);
	}
}
