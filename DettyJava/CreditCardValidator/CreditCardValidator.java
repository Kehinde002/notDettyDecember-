import java.util.Arrays;

public class CreditCardValidator{





public static int[] split(long numbers){
	int digit = 0;
	int count = 0;
  long temp = numbers;
	
	while(temp > 0){
	  
		temp = temp/10;
    count++;
		}
		
		int [] newArray = new int[count];
		for(int anotherIndex = newArray.length -1 ; anotherIndex >= 0; anotherIndex--){
		  digit = (int)(numbers % 10);
		  numbers = numbers /10;
		  newArray[anotherIndex] = digit;

		  }
		  
		return newArray;
	
	
	
}

public static boolean isValid(long numbers){
int [] array = CreditCardValidator.split(numbers);
 if (array.length < 13 || array.length > 16){
    return false;
 }
 else if (array[0] == 3 && array[1] == 7){
  return true;
  }
else if(array[0] == 4 || array[0] == 5 || array[0] == 6 ){
    return true;
}
else{
  return false;
  }
  }
  
  
public static String isCreditNumber(long numbers){
  int [] array = CreditCardValidator.split(numbers);
  int sumRight = 0;
  int sumLeft = 0;
  int digit = 0;
  int sumDigitRight = 0;
  int sumDigitLeft = 0;
  int totalSum = 0;
  int doubled = 0;
  for(int index = array.length -2 ; index >= 0 ; index -=2){
    doubled = array[index] * 2;
    if(doubled > 9){
      while(doubled > 0){
      digit = doubled % 10;
      doubled = doubled/ 10;
      sumDigitRight += digit;
      }
    }
    else{
    sumRight += array[index] * 2;
    }
  }
  for(int index = array.length -1; index >= 0 ; index -= 2){
    sumLeft += array[index] ;
    }
  totalSum = sumLeft + sumRight + sumDigitRight;
  if(totalSum % 10 == 0){
    return "valid";
  }
  else{
    return "not valid";
    }
}
}
