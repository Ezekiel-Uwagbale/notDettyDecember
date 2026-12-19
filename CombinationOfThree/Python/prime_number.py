number = int(input("Enter a number: "))
			
for counter in range(1, number+1):
    count = 0
    
    for divisor in range (1, counter+1):
        if (counter%divisor == 0):
            count+=1
    if (count==2):
        print(counter, " Number is a Prime Number")
    else:
        print(counter, " Number is not a Prime Number")
