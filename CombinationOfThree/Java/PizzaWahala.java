import java.util.Scanner;
	public class PizzaWahala {
		public static void main(String[]args) {
			Scanner input = new Scanner(System.in);
			
			System.out.print("Enter number of persons: ");
			int persons = input.nextInt();
			input.nextLine();
			
			if (persons < 1){
				System.out.println("Invalid Input!!!");
			}
			else {
			
			int sapaSizeSlices = 4;
			int smallMoneySlices = 6;
			int bigBoysSlices = 8;
			int odogwuSlices = 12;
			
			
			int sapaSize = 2500;
			int smallMoney = 2900;
			int bigBoys = 4000;
			int odogwu = 5200;
			
			
			int slices = 0;
			int price = 0;
			
			boolean validPizza = false;
			
			System.out.print("We have Sapa Size(#2500), Small Money(#2900), Big Boys(#4000), Odogwu(#5200)\nEnter the pizza type you want: ");
			String pizzaType = input.nextLine();
			
			if (pizzaType.equalsIgnoreCase("Sapa Size")) {
				slices = sapaSizeSlices;
				price = sapaSize;
				validPizza = true;
			}
			else if (pizzaType.equalsIgnoreCase("Small Money")) {
				slices = smallMoneySlices;
				price = smallMoney;
				validPizza = true;
			}
			else if (pizzaType.equalsIgnoreCase("Big Boys")) {
				slices = bigBoysSlices;
				price = bigBoys;
				validPizza = true;
			}
			else if (pizzaType.equalsIgnoreCase("Odogwu")) {
				slices = odogwuSlices;
				price = odogwu;
				validPizza = true;	
			}
			
			int boxes = 0;
			if(validPizza) {
				boxes = persons / slices;
				if (persons % slices != 0) {
						boxes++;
				}
				int totalSlices = boxes * slices;
				int leftOverSlices = totalSlices - persons;
				int totalCost = boxes * price;
				
				
				System.out.println("Boxes = " + boxes);
				System.out.println("Total cost = ₦" + totalCost);
				System.out.println("Leftover Slices = " + leftOverSlices);
				
			}
			else {
					System.out.println("Invalid Pizza Selection");
			}
			}
		}
	}
