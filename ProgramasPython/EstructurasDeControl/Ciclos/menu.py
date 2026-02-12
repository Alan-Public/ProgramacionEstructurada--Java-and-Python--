menu = """
===== General Menu =====
1/A)Opcion 1
2/B)Opcion 2
3/C)Opcion 3
4/S)Salir
Choose option: 
"""

opcion = input(menu).upper()


match opcion:
    case "1" | "A":
        print("option 1")
    case "2" | "B":
        print("option 2")
    case "3" | "C":
        print("option 3")
    case "4" | "S":
        print("option 4")
    case _:
        print("Invalid option")