"""
Un banco analiza solicitudes de crédito considerando:
• Ingreso mensual
• Antigüedad laboral (en años)
• Historial crediticio (1 = bueno, 2 = regular, 3 = malo)
Reglas:
• Crédito aprobado si:
o Ingreso ≥ $12,000
o Antigüedad ≥ 2 años
o Historial ≠ malo
• Crédito condicionado si:

o Ingreso ≥ $8,000
o Antigüedad ≥ 1 año
o Historial = regular
• En cualquier otro caso → crédito rechazado
Si el ingreso es mayor a $25,000, indicar:
“Cliente candidato a crédito premium”.
El sistema debe mostrar:
• Resultado de la evaluación
• Tipo de crédito asignado
"""

# Entrada de datos
monthly_income = float(input("Type the monthly income: "))
antiquity = int(input("Type the job antiquity in years: "))
credit_history = int(input("Type the credit history (1 = good, 2 = regular, 3 = bad): "))

# Evaluacion de los datos
if monthly_income < 0 or antiquity < 0 or credit_history < 1 or credit_history > 3: 
    print("Error, invalid data")
else:
    if monthly_income >= 12000 and antiquity >= 2 and credit_history != 3:
        if monthly_income > 25000:
            print("Client candidate for premium credit")
        else: 
            print("Credit approved")
    elif monthly_income >= 8000 and antiquity >= 1 and credit_history == 2:
        print("Conditional credit")
    else:
        print("Credit rejected")
