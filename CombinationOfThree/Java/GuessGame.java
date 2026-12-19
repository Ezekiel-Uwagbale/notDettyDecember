import java.util.Scanner;
	public class GuessGame {
		public static void main(String[]args) {
			Scanner input = new Scanner(System.in);
			
			System.out.print("\t\t\t\tGuessing Game\n");
			
			String secret = "0";
			
			while(!secret.equals("50")){
				System.out.print("\nGuess the number: ");
				secret = input.nextLine();
			
			 if (secret.equals("50")) {
			 	System.out.println("Congratulations, you got the number right 🎉");
			 	break;
				}
			
			try {
			  int number = Integer.parseInt(secret);
				if (number < 10) {
					System.out.println("You are much farther from the number");
				}
				else if (number >= 10 && number <= 19) {
					System.out.println("You are far from the number");
				}
				else if (number >= 20 && number <= 29) {
					System.out.println("You are getting close to the number");
				}
				else if (number >= 30 && number <= 39) {
					System.out.println("You are getting closer to the number");
				}
				else if (number >= 40 && number <= 49) {
					System.out.println("You are almost there");
				}
				else if (number >= 51 && number <= 60) {
					System.out.println("You are almost there");
				}
				else if (number >= 61 && number <= 70) {
					System.out.println("You are getting closer to the number");
				}
				else if (number >= 71 && number <= 80) {
					System.out.println("You are getting close to the number");
				}
				else if (number >= 81 && number <= 90) {
					System.out.println("You are far from the number");
				}
				else if (number >= 91) {
					System.out.println("You are much farther from the number");
				}
			}
			catch (NumberFormatException e){
				System.out.println("Invalid Input!!!");
			}
			}
		}
	}
