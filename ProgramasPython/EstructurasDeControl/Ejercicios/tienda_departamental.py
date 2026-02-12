"""
Una tienda solicita:
• Monto total de compra
• Tipo de cliente (1 = normal, 2 = miembro, 3 = empleado)
• Forma de pago (1 = efectivo, 2 = tarjeta)
Reglas:
• Cliente miembro obtiene 10 % de descuento.
• Empleado obtiene 20 % de descuento.
• Pago en efectivo obtiene 5 % adicional.
• Si el monto final supera los $5,000, se aplica un 8 % de impuesto.
El programa debe:
• Calcular descuentos según el tipo de cliente
• Aplicar descuentos acumulables
• Calcular impuestos si corresponde
• Mostrar:
o Subtotal
o Descuentos aplicados
o Impuestos
"""

# Entrada de datos
purchase = float(input("Type the total purchase amount: "))
customer_type = int(input("Type of customer (1 = normal, 2 = member, 3 = employee): "))
payment_method = int(input("Payment method (1 = cash, 2 = card): "))

# Validacion de los datos de entrada

if purchase < 0 or customer_type < 1 or customer_type > 3 or payment_method < 1 or payment_method > 2:
    print("Error invalid data.")
else:
    discount_rate = 0.0
    if customer_type == 2:
        discount_rate += purchase * 0.10
    elif customer_type == 3:
        discount_rate += purchase * 0.20
    else:
        discount_rate = 0.0
    
    if payment_method == 1:
        discount_rate += purchase * 0.05
    
    subtotal = purchase - discount_rate

    if subtotal > 5000:
        tax = subtotal * 0.08

    total = subtotal + tax

    output = f"Subtotal: {subtotal}\nDescuentos aplicados: {discount_rate}\nImpuestos: {tax}\nTotal a pagar: {total}"

    print(output)
    

