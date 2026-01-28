"""
Una universidad evalúa a sus alumnos considerando los siguientes datos:
• Calificación del primer parcial
• Calificación del segundo parcial
• Calificación del proyecto final
El sistema debe:
• Calcular el promedio final.
• Determinar el estatus del alumno según las reglas:
o Aprobado: promedio ≥ 70 y proyecto ≥ 60
o Extraordinario: promedio entre 50 y 69
o Reprobado: promedio < 50

Además:
• Si el promedio es mayor o igual a 95, mostrar el mensaje “Alumno con excelencia
académica”.
El programa deberá mostrar:
• Promedio final
• Estatus académico
• Mensaje adicional si aplica

"""

# Entrada de datos
partial1 = float(input("Type the grade of the first partial exam: "))
partial2 = float(input("Type the grade of the second partial exam: "))
finalProject = float(input("Type the grade of the final project: "))

# Calculo del promedio final
finalAverage = (partial1 + partial2 + finalProject) / 3

# Determinacion del estatus academico
if finalAverage < 0 or finalAverage > 100:
    print("Error, invalid grade")
else:
    if finalAverage >= 95 and finalProject >= 60:
        print(f"Final Average: {finalAverage}, Status: Approved, Message: Student with academic excellence")
    elif (finalAverage >= 70 and finalAverage < 95) and finalProject >= 60:
        print(f"Final Average: {finalAverage}, Status: Approved, Message: Student with academic excellence")
    elif 50 <= finalAverage < 70:
        print(f"Final Average: {finalAverage}, Status: Extraordinary")
    else:
        print(f"Final Average: {finalAverage}, Status: Failed")