public class HolidayTaskArray{
	public static void main(String[] args){
	String daysArray [] = {"first", "second", "third", "fourth","fifth","sixth","seventh","eighth","ninth","tenth","eleventh","twelfth"};
	String versesArray[] = {"A partridge in a pear tree","Two turtle doves ","Three french hens","Four calling birds","Five golden rings","Six geese a-laying","Seven swans a-swimming","Eight maids a-milking","Nine ladies dancing","Ten lords a-leaping","Eleven pipers piping","Twelve drummers drumming"};
	
	for(int index = 0; index < daysArray.length; index++){
		System.out.println("On the " + daysArray[index] + " day of Christmas my true love sent to me");
		for(int secondIndex = index; secondIndex >=0; secondIndex--){
		if(secondIndex == 0 && index > 0){
			 System.out.println("And " + versesArray[secondIndex]);
		}
		else{
		System.out.println(versesArray[secondIndex]);
		}
		
		
		
		
		
}
System.out.println();
	
	
	
	
	}
	
	
	
	
	
	
	}













































}
