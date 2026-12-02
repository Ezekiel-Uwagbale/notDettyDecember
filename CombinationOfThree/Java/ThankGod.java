import java.util.Scanner;
public class ThankGod {
	public static void main (String[]args) {
	  
	  System.out.println(goodlord());
	}
	
	public static String goodlord() {
	  Scanner input = new Scanner(System.in);
	  System.out.print("Enter a sentence: ");
	  String sentence = input.nextLine();
	  
	   String result = "";
	  
	  for (int counter = 0; counter < sentence.length(); counter++) {
	    if (sentence.charAt(counter)>=(int) 'a' && sentence.charAt(counter)<=(int) 'z') {
	      int minus = sentence.charAt(counter) - 32;
	      char character = (char) minus;
	      result += character;
	    }
	    else {
	      result += sentence.charAt(counter);
		  }
	}
        return result;
  }
}
