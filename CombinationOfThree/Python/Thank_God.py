def thank_god(sentence) :
	result=""

	for index in range(0, len(sentence)) :
		
		if (ord('a')<= ord(sentence[index]) <= ord('z')):
			minus = ord(sentence[index])-32
			character = chr(minus)
			result += character
			
		else :
			result += sentence[index]
		
	return result

sentence = input("Enter a sentence: ")
print(thank_god(sentence))
