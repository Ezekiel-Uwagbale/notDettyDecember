numbers = []
stop = "continue"
while (stop != "stop"):
   
    numbers.append(int(input("Enter a number: ")))
    stop = input("Enter 'stop' to terminate: ")
   
def collection(numbers):
    for index in range (len(numbers)):
        if (numbers[index] % 2 == 0):
            numbers[index] = True
        else :
            numbers[index] = False
    return numbers

      
print(collection(numbers))
