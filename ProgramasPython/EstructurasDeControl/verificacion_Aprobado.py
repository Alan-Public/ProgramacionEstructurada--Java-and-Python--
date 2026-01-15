#Solicitar al usuario que ingrese tres calificaciones
calificacion1 = float(input("Ingrese la primera calificación: "))
calificacion2 = float(input("Ingrese la segunda calificación: "))
calificacion3 = float(input("Ingrese la tercera calificación: "))

#Calcular el promedio de las calificaciones
promedio = (calificacion1 + calificacion2 + calificacion3) / 3

#Verificar si el promedio es mayor o igual a 7.0 para determinar si está aprobado o reprobado
if promedio >= 7.0:
    print("Aprobado con un promedio de: ", promedio)
else:
    print("Reprobado con un promedio de: ", promedio)