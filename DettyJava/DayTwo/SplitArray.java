import java.util.Arrays;

public class SplitArray{
  public static void main(String[] args){
  String sentence = "I love Programming";
  String [] result = isSplit(sentence);
  System.out.print(Arrays.toString(result));
  }

	public static String[] isSplit(String word){
		int count = 0;
		for(int index = 0; index< word.length(); index++){
			if(word.charAt(index) == ' '){
			count ++;
			}
		}
		String [] result = new String [count + 1];
			
		for(int secondIndex = 0; secondIndex< word.length(); secondIndex++){	
		if word.charAt(index) == ' '){
				continue;
			}
		else{
		result[secondIndex] = word.charAt(index);
		}
				
			return result;
		}
	}

	


