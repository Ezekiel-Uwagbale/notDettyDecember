public class ChristmasSong{
	public static void main(String[]args){
	
		for (int number = 1; number <= 12; number++){
			System.out.print("On the ");
			printDay(number);
			System.out.print(" day of Christmas, my true love gave to me: \n");
			
			for(int gift = number ; gift >= 1; gift--) {
			  if (number == 1){
			    System.out.println("A Partridge in a Pear Tree.");
			  }
        else {printGift(gift);}
      }
			System.out.println();
		}  
	}
	
	public static void printDay(int day){ 
		switch (day) {
			case 1: System.out.print("first"); break;
    		
    		case 2: System.out.print("second"); break;
    		
    		case 3: System.out.print("third"); break;
    			
    		case 4: System.out.print("fourth"); break;
    		
    		case 5: System.out.print("fifth"); break;
    		
    		case 6: System.out.print("sixth"); break;
    		
    		case 7: System.out.print("seventh"); break;
    		
    		case 8: System.out.print("eighth"); break;
    		
    		case 9: System.out.print("ninth"); break;
    		
    		case 10: System.out.print("tenth"); break;
    		
    		case 11: System.out.print("eleventh"); break;
    		
    		case 12: System.out.print("twelfth"); break;
    	}
  }
    	
  public static void printGift(int gift){ 
		switch (gift) {
			case 1: System.out.println("And a Partridge in a Pear Tree."); break;
    		
    		case 2: System.out.println("Two Turtle Doves."); break;
    		
    		case 3: System.out.println("Three French Hens."); break;
    			
    		case 4: System.out.println("Four Calling Birds."); break;
    		
    		case 5: System.out.println("Five Gold Rings."); break;
    		
    		case 6: System.out.println("Six Geese a-Laying."); break;
    		
    		case 7: System.out.println("Seven Swans a-Swimming."); break;
    		
    		case 8: System.out.println("Eight Maids a-Milking."); break;
    		
    		case 9: System.out.println("Nine Ladies Dancing."); break;
    		
    		case 10: System.out.println("Ten Lords a-Leaping."); break;
    		
    		case 11: System.out.println("Eleven Pipers Piping."); break;
    		
    		case 12: System.out.println("Twelve Drummers Drumming."); break;
    	}
	}
}

