asterisk = ""
stop = "0"

while (stop != "22") :
	stop = input("Enter 22 to terminate: ")
	if (stop == "22") :
		    break;
		
	try :
	    number = int(input("Enter a number between 1 to 15: "))
	    if (number < 1 or number > 15) :
		    print("INVALID INPUT!!!")
	    else :
	        for count in range (1, number+1) :
		        asterisk += "*"
	        asterisk += "\n"
	except ValueError :
	    print("INVALID INPUT!!!")
		
print(asterisk)
