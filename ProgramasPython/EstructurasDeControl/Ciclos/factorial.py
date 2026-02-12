
while True:
    number = int(input("\nType a value to calculate its factorial: "))

    if number >= 0:
        break

output = "\n"
factorial = 1

for i in range(2, number + 1):
    output += f"{factorial} * {i} = "
    factorial *= i
    output += f"{factorial}\n"

print(f"{output}\nThe factorial of {number} is: {factorial}\n")

