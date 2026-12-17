def days_input(day):
	match(day):
		case 1:
			return "The first day of Christmas my true love sent to me"
		case 2:
			return "The second day of Christmas my true love sent to me"
		case 3:
			return "The third day of Christmas my true love sent to me"
		case 4:
			return "The fourth day of Christmas my true love sent to me"
		case 5:
			return "The fifth day of Christmas my true love sent to me"
		case 6:
			return "The sixth day of Christmas my true love sent to me"
		case 7:
			return "The seventh day of Christmas my true love sent to me"
		case 8:
			return "The eight day of Christmas my true love sent to me"
		case 9:
			return "The ninth day of Christmas my true love sent to me"
		case 10:
			return "The tenth day of Christmas my true love sent to me"
		case 11:
			return "The eleventh day of Christmas my true love sent to me"
		case 12:
			return "The twelfth day of Christmas my true love sent to me"
		case _:
			return "Invalid"
			
			
def song_days_variation(day):
    for current_day in range(day,0,-1):
	    match(current_day):
		    case 12:
			    print("Twelve drummers drumming")
		    case 11:
			    print("Eleven pipers piping")
		    case 10:
			    print("Ten lords a-leaping")
		    case 9:
			    print("Nine ladies dancing")
		    case 8:
			    print("Eight maids a-milking")
		    case 7:
			    print("Seven swans a-swimming")
		    case 6:
			    print("Six geese a-laying")
		    case 5:
			    print("Five golden rings")
		    case 4:
			    print("Four calling birds")
		    case 3:
			    print("Three french hens")
		    case 2:
			    print("Two turtle doves")
		    case 1:
			    if day == 1:
				    print("A partridge in a pear tree")
			    else:
				    print("And A partridge in a pear tree")
		    case _:
			    print("Invalid")
			

day = 1
for index in range(1,13):
	print(days_input(day))
	song_days_variation(day)
	print()
	day += 1
	
