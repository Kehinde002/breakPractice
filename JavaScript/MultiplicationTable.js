const prompt = require("prompt-sync")({sigint: true});

let userInput = Number(prompt("Enter a number"));
for(let index = 0; index <= 10; index++){
	let multiplication = userInput * index;
	console.log(userInput + " " + "x" + " " + index + " " + "=" + " " + multiplication);
	}
