def solicitar_Valor():
        valor =input("Ingrese un valor: ")

        if valor.isdigit():
            print(valor, " es entero")
            valor = int(valor)
            if valor > 0:
                print(" y positivo")
                return valor
            else:
                print(valor, " no es positivo")
                solicitar_Valor()
        else:
            print(valor, " no es entero")
            solicitar_Valor()


def tablas(valor):
    salida=""
    for i in range (1,11):
        salida+= f"{i} x {valor} = {i*valor}\n"

    return salida

numeroTabla= solicitar_Valor()
salida = tablas(numeroTabla)
print(salida)

