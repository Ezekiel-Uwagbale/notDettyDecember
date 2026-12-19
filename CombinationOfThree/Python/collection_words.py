words = []

stop = "start"
while (stop != "stop"):

	words.append(input("Enter a word: ))
	stop = input ("Enter 'stop to terminate: ").upper()
	
def collection(words):
	for index in range(len(words)):
		if (words[index] == " "):
			words.pop(" ")
	return words
	
print(collection(words))
