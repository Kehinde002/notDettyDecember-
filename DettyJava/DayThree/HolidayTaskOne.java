

public class HolidayTaskOne{

public static String daysInput(int day)
{
switch(day)
{
case 1:
	return "The first day of Christmas my true love sent to me";
case 2:
	return "The second day of Christmas my true love sent to me";
case 3:
	return "The third day of Christmas my true love sent to me";
case 4:
	return "The fourth day of Christmas my true love sent to me";
case 5:
	return "The fifth day of Christmas my true love sent to me";
case 6:
	return "The sixth day of Christmas my true love sent to me";
case 7:
	return "The seventh day of Christmas my true love sent to me";
case 8:
	return "The eight day of Christmas my true love sent to me";
case 9:
	return "The ninth day of Christmas my true love sent to me";
case 10:
	return "The tenth day of Christmas my true love sent to me";
case 11:
	return "The eleventh day of Christmas my true love sent to me";
case 12:
	return "The twelfth day of Christmas my true love sent to me";
default:
	return "Invalid";
	
}

}

public static void songDaysVariation(int day)
{
switch(day)
{
case 12:
	 System.out.println("Twelve drummers drumming");
case 11:
	 System.out.println("Eleven pipers piping");
case 10:
	System.out.println( "Ten lords a-leaping");
case 9:
	System.out.println("Nine ladies dancing");
case 8:
	System.out.println("Eight maids a-milking");
case 7:
	System.out.println("Seven swans a-swimming");
case 6:
	System.out.println("Six geese a-laying");
case 5:
	System.out.println("Five golden rings");
case 4:
	System.out.println("Four calling birds");
case 3:
	System.out.println("Three french hens");
case 2:
	System.out.println("Two turtle doves ");
case 1:
	if(day == 1)
	{
		System.out.println("A partridge in a pear tree");
	}
	else
	{
		System.out.println("And A partridge in a pear tree");
	}
	break;
default:
	System.out.println("Invalid");
	
}

}






public static void main(String[] args){
int day =  1;


while(day <= 12)
{
System.out.println(daysInput(day));
songDaysVariation(day);
System.out.println();
day++;


}





}






}
