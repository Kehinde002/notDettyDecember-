



const daysInput = (day)=>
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

const songDaysVariation= (day)=>
{
switch(day)
{
case 12:
	 console.log("Twelve drummers drumming");
case 11:
	 console.log("Eleven pipers piping");
case 10:
	console.log( "Ten lords a-leaping");
case 9:
	console.log("Nine ladies dancing");
case 8:
	console.log("Eight maids a-milking");
case 7:
	console.log("Seven swans a-swimming");
case 6:
	console.log("Six geese a-laying");
case 5:
	console.log("Five golden rings");
case 4:
	console.log("Four calling birds");
case 3:
	console.log("Three french hens");
case 2:
	console.log("Two turtle doves ");
case 1:
	if(day == 1)
	{
		console.log("A partridge in a pear tree");
	}
	else
	{
		console.log("And A partridge in a pear tree");
	}
	break;
default:
	console.log("Invalid");
	
}

}







let day =  1;


while(day <= 12)
{
console.log(daysInput(day));
songDaysVariation(day);
console.log();
day++;


}













