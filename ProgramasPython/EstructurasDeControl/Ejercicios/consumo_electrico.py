"""
Una compañía de energía eléctrica desea desarrollar un programa que permita calcular el monto a
pagar de un usuario doméstico.
El sistema debe solicitar:
• Consumo mensual en kilowatts-hora (kWh)
• Tipo de tarifa:

o 1 = Básica
o 2 = Intermedia
o 3 = Alta
Reglas de cálculo:
Tarifa básica
• Costo por kWh: $0.85
• Si el consumo es mayor a 250 kWh, aplicar un recargo del 12 %.
Tarifa intermedia
• Costo por kWh: $1.25
• Si el consumo está entre 300 y 500 kWh, aplicar recargo del 10 %.
• Si el consumo es mayor a 500 kWh, aplicar recargo del 18 %.
Tarifa alta
• Costo por kWh: $2.10
• Si el consumo es mayor a 400 kWh, aplicar recargo del 25 %.
Condiciones adicionales:
• Si el monto final supera los $1,500, mostrar el mensaje:
“Consumo elevado: se recomienda ahorro de energía”.
• Si el consumo es menor a 100 kWh, mostrar:
“Usuario con consumo eficiente”.

El programa deberá mostrar:
• Tipo de tarifa aplicada
• Consumo registrado
• Costo por kWh
• Recargos aplicados
• Total a pagar
• Mensajes adicionales si corresponden
"""

# Entrada de datos
consumption_kwh = float(input("Type the monthly consumption in kWh: "))
tariff_type = input("Type the tariff type (basic, intermediate, high): ").lower

# Calculo del monto a pagar

if tariff_type == "basic":
    cost_per_kwh = 0.85
    total = consumption_kwh * cost_per_kwh
    if consumption_kwh > 250:
        total += total * 0.12
    print(f"Basic tariff\nConsumption: {consumption_kwh} kWh\nCost per kWh: ${cost_per_kwh}\nTotal to pay: ${total}")
elif tariff_type == "intermediate":
    cost_per_kwh = 1.25
    total = consumption_kwh * cost_per_kwh
    if 300 <= consumption_kwh <= 500:
        total += total * 0.10
    elif consumption_kwh > 500:
        total += total * 0.18
    print(f"Intermediate tariff\nConsumption: {consumption_kwh} kWh\nCost per kWh: ${cost_per_kwh}\nTotal to pay: ${total}")
elif tariff_type == "high":
    cost_per_kwh = 2.10
    total = consumption_kwh * cost_per_kwh
    if consumption_kwh > 400:
        total += total * 0.25
    print(f"High tariff\nConsumption: {consumption_kwh} kWh\nCost per kWh: ${cost_per_kwh}\nTotal to pay: ${total}")

# Mensajes adicionales
if total > 1500:
    print("High consumption, energy saving is recommended")
if consumption_kwh < 100:
    print("User with efficient consumption")