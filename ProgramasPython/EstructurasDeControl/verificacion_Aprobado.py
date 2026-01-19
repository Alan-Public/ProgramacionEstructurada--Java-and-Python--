#Solicitar al usuario que ingrese tres calificaciones
calificacion1 = float(input("Ingrese la primera calificación: "))
calificacion2 = float(input("Ingrese la segunda calificación: "))
calificacion3 = float(input("Ingrese la tercera calificación: "))

#Calcular el promedio de las calificaciones
promedio = (calificacion1 + calificacion2 + calificacion3) / 3

#Verificar si el promedio es mayor o igual a 7.0 para determinar si está aprobado o reprobado
if promedio >= 7.0 and promedio <=10.0:
    if promedio >=7.1 and promedio <=7.5:
        print("Aprobado con un promedio bajo de: ", promedio)
    elif promedio >=7.6 and promedio <=8.7:
        print("Aprobado con un promedio medio de: ", promedio)
    else:
        print("Aprobado con un promedio alto de: ", promedio)
elif promedio >=0.0 and promedio <7.0:
    print("Reprobado con un promedio de: ", promedio)
else:
    print("Error: El promedio calculado es invalido.")