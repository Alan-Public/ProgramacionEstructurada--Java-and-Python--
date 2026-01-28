"""
El sistema de verificación vehicular solicita:
• Año del vehículo
• Tipo de vehículo (1 = particular, 2 = carga, 3 = público)
• Nivel de emisiones contaminantes
Reglas:
• Si el vehículo es particular y tiene emisiones ≤ 50 → Verificación aprobada
• Si es carga y emisiones ≤ 70 → Verificación aprobada
• Si es público y emisiones ≤ 60 → Verificación aprobada
• En cualquier otro caso → Verificación rechazada
Además:
• Si el año del vehículo es menor a 2005, mostrar advertencia:
“Vehículo antiguo, requiere revisión especial”
El programa debe mostrar:
• Resultado de la verificación
• Advertencias si existen
"""

# Entrada de datos
vehicle_year = int(input("Type the vehicle year: "))
vehicle_type = input("Type the vehicle type (particular, charge, public): ").lower
emission_level = float(input("Type the emission level: "))

# Validacion de los datos de entrada

if vehicle_year < 0 or vehicle_year > 2027 or emission_level < 0:
    print("Error, invalid data")
else:
# Verificacion vehicular
    if vehicle_type == "particular":
        if emission_level <= 50:
            print("Vehicle verification approved")
        else:
            print("Vehicle verification rejected")
    elif vehicle_type == "charge":
        if emission_level <= 70:
            print("Vehicle verification approved")
        else:
            print("Vehicle verification rejected")
    elif vehicle_type == "public":
        if emission_level <= 60:
            print("Vehicle verification approved")
        else:
            print("Vehicle verification rejected")
    else:
        print("Error, invalid vehicle type")

    # Advertencia por antiguedad del vehiculo
    if vehicle_year < 2005:
        print("Old vehicle, requires special inspection")


