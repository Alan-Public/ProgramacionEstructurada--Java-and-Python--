# Calcular el sueldo de un empleado, 
# solicitar el nombre del empleado, 
# horas trabajadas y cuota por hora.
#       
# El sueldo se calcula de la siguiente
# forma: si el numero de horas trabajadas
# es mayor que 40, el excedente de 40 se 
# paga al doble de la cuota por hora.

# En caso que no ser mayor que 40, se
# paga la cuota por hora normalmente.
#
# Se debe mostrar el nombre del empleado, 
# las horas trabajadas, horas extras y 
# el sueldo.

# Solicitar datos
name = input("Type the employee's name: ")
hours_worked = int(input("Type the number of hours worked: "))
rate_per_hour = float(input("Type the rate per hour: "))

# Calcular sueldo
if hours_worked > 40:
    salary = (40 * rate_per_hour) + ((hours_worked - 40) * rate_per_hour * 2)
    extra_hours = hours_worked - 40
elif hours_worked > 0 and hours_worked <= 40:
    salary = hours_worked * rate_per_hour
    extra_hours = 0
else:
    print("Error")

# Mostrar resultados
output = f"""====== Employee Salary Details ======\n
Employee Name: {name}\n
Hours Worked: {hours_worked}\n
Extra Hours: {extra_hours}\n
Salary: {salary}"""

print(output)