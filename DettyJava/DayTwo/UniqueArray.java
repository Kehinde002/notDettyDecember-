import java.util.Arrays;
public class UniqueArray{
	public static void main(String[] args){
	int [] numbers = { 1,2,2,4,4,5,6};
	int [] result = isUnique(numbers);
	System.out.print(Arrays.toString(result));
	}


	public static int [] isUnique(int [] number){
	int count = 0;
		for(int index = 0; index < number.length; index++){
		  boolean isSeen = false;
		  for(int secondIndex = 0; secondIndex < index; secondIndex++){
			  if(number[index] == number[secondIndex]){
				  isSeen = true;
				  break;
			}
		}
		if(!isSeen){
			count++;
			}
		
		}
	int [] unique = new int[count];
	int uniqueIndexTrack = 0;
	for(int uniqueIndex = 0; uniqueIndex < number.length; uniqueIndex++){
	  boolean isSeen = false;
	for(int anotherIndex = 0; anotherIndex < uniqueIndex; anotherIndex++){
		if(number[uniqueIndexTrack] == number[anotherIndex]){
			isSeen = true;
			break;
		}
		}
	
		if(!isSeen){
			unique[uniqueIndex] = number[uniqueIndex];
			uniqueIndexTrack ++;
			
		}
		}
	return unique;
	}
			
		
			
				
			}




