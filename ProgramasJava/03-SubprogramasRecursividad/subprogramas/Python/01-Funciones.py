# Funcion que no retorna valor y no recibe parametros
def saludar():
    print("Hola funciones")

saludar()

# Funcion que no retorna valor pero recibe parametros
def saludar2(nombre):
    print(f"hola ",{Nombre})

saludar2("Alan")

#Funcion con retorno 
def sumar(a,b):
    return a+b

suma = sumar(10,2)
print(suma)

# Funcion con parametros por posicion
def multi(x,y):
    return x*y

print(10,9)

# Parametros por nombre
m = multi(y=23,x=45)

# Funcion con multiples valores de retorno
def operaciones(a,b) :
    suma= a+b
    resta=a-b
    return suma, resta 

s,r = operaciones(10,2)
print(f"Suma: {s}, Resta: {r}")

# Funcion con valor por defecto
def saludar2(nombre="Invitado"):
    print("Hola", nombre)

# Funcion con parametros arbitrarios

def sumar_todos(*numeros):
    return sum(numeros)
print(sumar_todos(1,2,3,4,5,6,7,8,9,0))