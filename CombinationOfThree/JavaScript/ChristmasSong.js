for (let number = 1; number <= 12; number++){
	console.log("On the " + printDay(number) + " day of Christmas, my true love gave to me: ");
			
    for(let gift = number ; gift >= 1; gift--) {
		if (number == 1){
		    console.log("A Partridge in a Pear Tree.");
		}
        else {console.log(printGift(gift));}
    }
		console.log(); 
}
	
function printDay(day){ 
	switch (day) {
	    case 1: return "first"; 

    	    case 2: return "second";
 
    		case 3: return "third";
    			
    		case 4: return "fourth";

    		case 5: return "fifth";

    		case 6: return "sixth"; 

    		case 7: return "seventh"; 

    		case 8: return "eighth"; 

    		case 9: return "ninth";
    		
    		case 10: return "tenth";
    		
    		case 11: return "eleventh";
    		
    		case 12: return "twelfth"; 
    	}
 }
    	
function printGift(gift){ 
	switch (gift) {
		case 1: return "And a Partridge in a Pear Tree.";
    		
    		case 2: return "Two Turtle Doves.";
    		
    		case 3: return "Three French Hens.";
    			
    		case 4: return "Four Calling Birds.";
    		
    		case 5: return "Five Gold Rings."; 
    		
    		case 6: return "Six Geese a-Laying.";
    		
    		case 7: return "Seven Swans a-Swimming.";
    		
    		case 8: return "Eight Maids a-Milking.";
    		
    		case 9: return "Nine Ladies Dancing.";
    		
    		case 10: return "Ten Lords a-Leaping.";
    		
    		case 11: return "Eleven Pipers Piping.";
    		
    		case 12: return "Twelve Drummers Drumming.";
    	}
}


