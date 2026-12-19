let gifts = [];
	  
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
	  
for (let number = 1; number <= 12; number++){
	console.log("On the " + printDay(number) + " day of Christmas, my true love gave to me: ");
			
	for(let gift = number - 1; gift >= 0; gift--) {
	    if (number == 1){
			console.log(gifts[0]);
		}
        else{
    		console.log("And " + gifts[gift]);
        } 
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
