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

gifts = []
	  
gifts.append("A Partridge in a Pear Tree.")
gifts.append("Two Turtle Doves.")
gifts.append("Three French Hens.")
gifts.append("Four Calling Birds.")
gifts.append("Five Gold Rings.")
gifts.append("Six Geese a-Laying.")
gifts.append("Seven Swans a-Swimming.")
gifts.append("Eight Maids a-Milking.")
gifts.append("Nine Ladies Dancing.")
gifts.append("Ten Lords a-Leaping.")
gifts.append("Eleven Pipers Piping.")
gifts.append("Twelve Drummers Drumming.")

for number in range(1,13):
    print("On the " + print_day(number) + " day of Christmas, my true love gave to me: ")
			
    for gift in range(number - 1, -1, -1):
        if (number == 1):
            print(gifts[0])
        elif(gift == 0 and number > 1):
            print("And", gifts[0])
        else:
            print(gifts[gift])
            
    print()
