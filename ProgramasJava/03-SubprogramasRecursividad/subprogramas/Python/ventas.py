'''
    Crea un programa que solicite el nombre del cliente
    pide la cantidad de productos comprados,
    pide el precio de cada producto, clcule el total y aplique un descuento

    10% si el total es mayor a 1000
    5% si el total es mayor a 500

    Mostrar el total final
    Debe:
    Validar que cantidades y precio sean positivos

'''

def iniciar():
    precio_productos(3)

def imprimir(nombre, total, subtotal):
    pass

def pedir_nombre():
    while True:

        nombre = input("Ingrese el nombre del cliente:\n").strip()

        if validar_vacio_nulo(nombre):
            if validar_longitud(nombre):
                if validar_numeros(nombre):
                    return nombre
                else:
                    print("Ingrese un nombre valido sin numeros")
            else:
                print("Ingrese un nombre valido entre 1 y 10 letras")
        else:
            print("Ingrese un nombre valido sin espacios o vacio")

def cantidad_productos():
    while True:
        try:
            cantidad = int(input("Ingrese la cantidad de productos:\n"))
        except ValueError:
            print("Ingrese una cantidad valida")



def precio_productos(cantidad):
    for i in range(cantidad):
        precio = float(input(f"Ingrese le precio del producto {i+1}:\n"))

        if type(precio) is float:
            subtotal += precio
        else:
            print("Ingrese una cantidad valida")




        
def validar_numeros(nombre):
    for char in nombre:
        if char.isdigit():
            return False
    return True

def validar_longitud(nombre):
    if len(nombre)>0 and len(nombre)<10:
        return True
    else:
        return False

def validar_vacio_nulo(nombre):
    if nombre:
        return True
    else:
        return False
    

iniciar()




