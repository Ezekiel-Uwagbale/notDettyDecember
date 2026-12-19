import java.util.Scanner;
	public class PaymentCalculation {
		public static void main(String[]args) {
			Scanner input = new Scanner(System.in);
			
			int payment = 0;
			int basePay = 5000;
			
			int amountPerParcelLessThan50Percent = 160;
			int amountPerParcelEqualTo50To59Percent = 200;
			int amountPerParcelEqualTo60To69Percent = 250;
			int amountPerParcelGreaterOrEqualTo70Percent = 500;
			
			System.out.print("\t\tWELCOME TO BACK TO SENDER LOGISTICS SERVICES");
			
			String stop = "Not Done";
			
			while (!stop.equals("done".toUpperCase())) {
			
			System.out.print("\n\nEnter 'done' to terminate: ");
			stop = input.nextLine();
			
			if (stop.equals("done")) {
			  break;
			}
			
			System.out.print("Enter your amount of delivery: ");
			String amount = input.nextLine();
			try {
			  int value = Integer.parseInt(amount);
			  
			  if(value < 1){
			    System.out.println("Invalid Input!!!");
			  }
			  else {
			    if (value < 50) {
			      payment = value * amountPerParcelLessThan50Percent + basePay;
			      System.out.println("Payment = ₦" + payment);
			    }
			    else if (value >= 50 && value <= 59) {
			      payment = value * amountPerParcelEqualTo50To59Percent + basePay;
			      System.out.println("Payment = ₦" + payment);
		      }
		      else if (value >= 60 && value <= 69) {
			      payment = value * amountPerParcelEqualTo60To69Percent + basePay;
			      System.out.println("Payment = ₦" + payment);
			    }
		      else if (value >= 70) {
			      payment = value * amountPerParcelGreaterOrEqualTo70Percent + basePay;
			      System.out.println("Payment = ₦" + payment);
			    }
		    }
      }
      catch (NumberFormatException e) {
        System.out.println("Invalid Input!!!");
      }
      }
    }
  }
