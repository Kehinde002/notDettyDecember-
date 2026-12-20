import java.util.Random;
public class RollingDice{
	public static void main(String[] args){
	Random random = new Random();
	int [] sums = {2,3,4,5,6,7,8,9,10,11,12};
	int [] tally = new int[11];
	
	int die1 = 0;
	int die2 = 0;
	int sum = 0;
	for(int roll = 0; roll < 36_000_000; roll++){
	die1 = random.nextInt(1,7);
	die2 = random.nextInt(1,7);
	sum = die1 + die2;
	countTally(sum,sums,tally);
	
	}
	displayArray(sums,tally);
	
	
	}
	
	
	public static void countTally(int sum , int[] sums, int [] tally){
	
	for(int index = 0; index < sums.length ; index++){
	if(sum == sums[index]){
	
	tally[index] ++;
	}
	
	}
	}
	
	public static  void displayArray(int [] sums, int [] tally){
	for(int index = 0; index < sums.length ; index++){
		System.out.printf("%d\t%d%n",sums[index],tally[index]);
	}
	
	
	}
	
	}



