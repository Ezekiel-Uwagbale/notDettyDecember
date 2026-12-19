import java.util.Scanner;
	public class Atm {
		public static void main(String[]args) {
			Scanner input = new Scanner(System.in);
			
			while(true) {

			System.out.print("============================\n\n\tWELCOME TO ATM\n\n============================\n\n\tHello Welcome!\nWhat would you like to do today?\n\n1 Check account balance\n2 Cash deposit\n3 Cash withdrawal\n4 Fund Transfer\n5 Bill Payment\n0 Exit\n\n============================\nSelect an option: ");
			int option = input.nextInt();
			
			if (option == 0) {
			  break;
			}
			
			if (option == 4) {
			  System.out.println("1 Transfer to own bank");
			  System.out.println("2 Transfer to another bank");
			  System.out.println("0 Main menu");
			  
			  System.out.print("Select an option: ");
			  option = input.nextInt();
			  if(option == 0) {
			    System.out.println("1 Check account balance");
			    System.out.println("2 Cash deposit");
			    System.out.println("3 Cash withdrawal");
			    System.out.println("4 Fund Transfer");
			    System.out.println("5 Bill Payment");
			    System.out.println("0 Exit");
			    
			    System.out.print("Select an option: ");
			    option = input.nextInt();
			    if (option == 0) {
			      break;
			    }
			  }
			}
		}
	}
}
