const prompt = require("prompt-sync")();
			
let number = Number(prompt("Enter a number: "));
			
		for (let counter = 1; counter <= number; counter++){
			let count = 0;
		for(let divisor = 1; divisor <= counter; divisor++){
			if (counter%divisor == 0) {
				count++;
			}
		}
			if (count==2) {
			    console.log(counter + " Number is a Prime Number"); 
			}
			else {
			    console.log(counter + " Number is not a Prime Number");
			  }
		  }
