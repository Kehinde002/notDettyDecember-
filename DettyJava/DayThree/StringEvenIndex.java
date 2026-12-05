public class StringEvenIndex{
	public static void main(String[] args){
		String sentence = "i am exhausted but i will keep going";
		findEvenIndexCharacter(sentence);
	}


	public static void findEvenIndexCharacter(String word){
		for(int index = 0; index < word.length() ; index ++){
				if(word.charAt(index) == ' '){
				  continue;
				}
				if(index % 2 == 0){
				  System.out.print(word.charAt(index));
				  }
				
			}
		}
	  
	}

