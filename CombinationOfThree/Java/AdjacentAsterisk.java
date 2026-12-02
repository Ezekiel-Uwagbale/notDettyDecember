import java.util.Scanner;
	public class AdjacentAsterisk {
		public static void main(String[]args) {
			Scanner input = new Scanner(System.in);
			
			String stop = "0";
			String asterisk = "";
			
		  while (!stop.equals("22")) {  
		  System.out.print("Enter 22 to terminate: ");
      stop = input.nextLine();
      
      if(stop.equals("22")) {
		    break;
		  }
		  System.out.print("Enter a number between 1 to 15: ");
		  String number = input.nextLine();
		  
		  try {
		    int value = Integer.parseInt(number);
		    if (value<1 || value>15) {
		    System.out.println("INVALID INPUT!!!");
		    }
		    else{
		    for(int count = 1; count<= value; count++) {
		        asterisk += "*";
		    }
		        asterisk += "\n";
		  }
		  }
		  catch (NumberFormatException e) {
		  System.out.println("INVALID INPUT!!!");
      }
	  }
	    System.out.print(asterisk);
  }
}
 
