public class ChristmasSong1{
	public static void main(String[]args){
	
	  String[] gifts = new String[12];
	  
	  gifts[0] = "A Partridge in a Pear Tree.";
	  gifts[1] = "Two Turtle Doves.";
	  gifts[2] = "Three French Hens.";
	  gifts[3] = "Four Calling Birds.";
	  gifts[4] = "Five Gold Rings.";
	  gifts[5] = "Six Geese a-Laying.";
	  gifts[6] = "Seven Swans a-Swimming.";
	  gifts[7] = "Eight Maids a-Milking.";
	  gifts[8] = "Nine Ladies Dancing.";
	  gifts[9] = "Ten Lords a-Leaping.";
	  gifts[10] = "Eleven Pipers Piping.";
	  gifts[11] = "Twelve Drummers Drumming.";
	  
	  
	  
		for (int number = 1; number <= 12; number++){
			System.out.print("On the ");
			printDay(number);
			System.out.print(" day of Christmas, my true love gave to me: \n");
			
			for(int gift = number - 1; gift >= 0; gift--) {
			  if (number == 1){
			    System.out.println(gifts[0]);
			  }
        else{
          System.out.println("And " + gifts[gift]);
        } 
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
}
