public class LetterChange{
 public static void main(String[] args){
    String name = "The lord is Good";
    String result = uppercase(name);
    System.out.print(result);
  }



	public static String uppercase(String sentence){
	String result = "";
	char [] smallLetters = {'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
	  String smallText = new String(smallLetters);
	  System.out.println(smallText);
	char [] capitalLetters = {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};
	

	for(int index = 0; index < sentence.length(); index++){
	  boolean seen = false;
	  for(int smallIndex = 0; smallIndex < smallLetters.length; smallIndex++){
			if(sentence.charAt(index) == smallLetters[smallIndex]){
				seen = true;
				result = result + capitalLetters[smallIndex];
				break;
				}
				}
				if(seen == false){
					result = result + sentence.charAt(index);
				
			}
	}
	return result;
	
	}
	}
