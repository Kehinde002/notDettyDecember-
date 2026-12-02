public class Pizza{
	public static int pizzaOrder(int peopleCount String pizzaType){
		int pizzaSlices = 0;
		int pricePerBox = 0;
		
		if(pizzaType.equalsIgnoreCase("Sapa size")){
			pizzaSlices = 4;
			pricePerBox = 2500;
		else if(pizzaType.equalsIgnoreCase("Small Money")){
			pizzaSlices = 6;
			pricePerBox = 2900;
		}
		else if(pizzaType.equalsIgnoreCase("Big boys")){
			pizzaSlices = 8;
			pricePerBox = 4000;
		}
		else if(pizzaType.equalsIgnoreCase("Odogwu")){
			pizzaSlices = 12;
			pricePerBox = 5200;
		}
		else{
		  System.out.print("Invalid Pizza type selected");
		  return;
		  }
		int BoxesCount = Math.ceil(peopleCount/pizzaSlices);
		int slicesLeft = (pizzaSlices * BoxesCount) - peopleCount
		int price = pricePerBox * pizzaSlices;
		
		System.out.print("Number of boxes of Pizza to buy : " + BoxesCount);
		System.out.print("Number of slices left over serving : " + slicesLeft);
		System.out.print("price: N" +  price);
		return price;
	}
}
