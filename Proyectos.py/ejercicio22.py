def precio_entrada(edad):
    if edad < 5:
        return "GRATIS"
    elif edad >= 5 and edad <= 12:
        return "10 dolares"
    elif edad >= 13 and edad <= 64:
        return "20 dolares"
    else:
        return "15 dolares"
edad = int(input("ingrese la edad del cliente: "))    
print(precio_entrada(edad))
