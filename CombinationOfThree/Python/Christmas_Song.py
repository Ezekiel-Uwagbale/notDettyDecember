def print_day(day):
    match (day):
        case 1: return "first"
    		
        case 2: return "second" 
        
        case 3: return "third" 
        
        case 4: return "fourth"
        
        case 5: return "fifth"
        
        case 6: return "sixth" 
        
        case 7: return "seventh"
        
        case 8: return "eighth"
        
        case 9: return "ninth" 
        
        case 10: return "tenth" 
        
        case 11: return "eleventh"
        
        case 12: return "twelfth"
    
    
def print_gift(gift): 
	match (gift):
		case 1: return "And a Partridge in a Pear Tree."
    		
		case 2: return "Two Turtle Doves."
    		
		case 3: return "Three French Hens."
    			
		case 4: return "Four Calling Birds."
    		
		case 5: return "Five Gold Rings."
    		
		case 6: return "Six Geese a-Laying."
    		
		case 7: return "Seven Swans a-Swimming."
    		
		case 8: return "Eight Maids a-Milking."
    		
		case 9: return "Nine Ladies Dancing."
    		
		case 10: return "Ten Lords a-Leaping."
    		
		case 11: return "Eleven Pipers Piping."
    		
		case 12: return "Twelve Drummers Drumming."
		

for number in range(1,13):
    print("On the " + print_day(number) + " day of Christmas, my true love gave to me: ")
			
    for gift in range(number, 0, -1):
        if (number == 1):
            print("A Partridge in a Pear Tree.")
        else: 
            print(print_gift(gift))
      	
    print()
