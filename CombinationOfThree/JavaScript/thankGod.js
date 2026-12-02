const prompt = require("prompt-sync")();
let sentence = prompt("Enter a sentence: ");

function thankGod (sentence) {

	   let result = "";
	  
	  for (let counter = 0; counter < sentence.length; counter++) {
	    if (sentence.charCodeAt(counter)>='a'.charCodeAt(0) && sentence.charCodeAt(counter)<='z'.charCodeAt(0)) {
	    
	      let minus = sentence.charCodeAt(counter) - 32;
	      let character = String.fromCharCode(minus);
	      result += character;
	    }
	    else {
	      result += sentence[counter];
		  }
	}
        return result;
}
    console.log(thankGod(sentence));
