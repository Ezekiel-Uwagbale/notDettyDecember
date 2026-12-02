const prompt = require("prompt-sync")();

let stop = "0";
let asterisk = ""
while(stop != "22") {
	stop = prompt("Enter 22 to terminate: ");
	if (stop == "22") {
		break;
	}
	let number = Number(prompt("Enter a number between 1 to 15: "));
	
	if (Number.isNaN(number) || number < 1 || number > 15) {
		console.log("INVALID INPUT!!!");
	}
	else {
		for (let count=1; count<= number; count++){
			asterisk += "*";
		}
			asterisk += "\n";
	}
}
console.log(asterisk);
