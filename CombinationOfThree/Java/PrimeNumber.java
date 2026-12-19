import java.util.Scanner;
	public class PrimeNumber {
		public static void main(String[]args) {
			Scanner input = new Scanner(System.in);
			
			System.out.print("Enter a number: ");
			int number = input.nextInt();
			
			for (int counter = 1; counter <= number; counter++){
			int count = 0;
			for(int divisor = 1; divisor <= counter; divisor++){
				if (counter%divisor == 0) {
					count++;
			  }
			}
				if (count==2) {
			    System.out.print(counter); 
				  System.out.println(" Number is a Prime Number");
			  }
			  else {
			    System.out.print(counter);
				  System.out.println(" Number is not a Prime Number");
			  }
		  }
	  }
  }
