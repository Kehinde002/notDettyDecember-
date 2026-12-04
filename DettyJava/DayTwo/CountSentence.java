public class CountSentence{
	public static void main(String [] args){
	String word = "Every day there is task about Programming and we will survive";
	int result = isCount(word);
	System.out.print(result);
	}

	public static int isCount( String sentence){
	int letterCount = 0;
	int longWordCount = 0;
	
	for(int index =0; index < sentence.length(); index++){
	 char character = sentence.charAt(index);
	 if(character == ' '){
	 	if(letterCount > 5){
		longWordCount++;
	 	}
	 	letterCount = 0;
	 }
	 else{
	 	letterCount++;
	 }
	 }
	if(letterCount > 5){
		longWordCount++;
	}
	return longWordCount;
}
}
