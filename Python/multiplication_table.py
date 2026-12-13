user_input = int(input("Enter a number: " ))


for index in range(1,11):
	multiplication = user_input * index
	print(user_input, "x", index, "=",multiplication, sep = ' ', end = '\n')
