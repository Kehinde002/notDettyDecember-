public class InLove{
	public static void main(String[] args){
	int malePetalCount = 4;
	int femalePetalCount = 5;
	boolean result = trueLove(malePetalCount,femalePetalCount);
	System.out.print(result);
	}





	public static boolean trueLove(int malePetal, int femalePetal){
		if(malePetal % 2 == 0 && femalePetal % 2 != 0){
			return true;
		}
		else{
			return false;
		}
		}
}
