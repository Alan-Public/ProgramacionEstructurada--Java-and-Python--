"""
En una fabrica de computadoras se planea ofrecer a los clientes
un descuento que depende del numero de computadoras que compre.
Si las computadoras son menos de 5 se les da un 10% de descuento 
sobre el total de la compra. Si el numero de computadoras es
mayor o igual a 5 pero menos de 10 se les da un 20% de descuento
y si son 10 o mas se les da un 40% de descuento. El precio de cada
computadora es de $11000.
"""
num_computers= int(input("Enter the number of computers to buy: "))
price = float(input("Enter the price for computer: "))

if num_computers < 5 and num_computers > 0:
    final_price= num_computers * price * 0.90
elif num_computers >= 5 and num_computers < 10:
    final_price= num_computers * price * 0.80
elif num_computers >= 10:
    final_price= num_computers * price * 0.60
else:
    print ("Error")

print("The final price for ", num_computers, " computers to pay is: $", final_price)