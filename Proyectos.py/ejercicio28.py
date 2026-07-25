def clasificar_edad(edad):
    match edad:
        case n if n > 0 and n <= 12:
            return "niño"
        case n if n >= 13 and n <= 17:
            return "adolescente"
        case n if n >= 18 and n <= 64:
            return "adulto"
        case n if n > 65:
            return "anciano"
        case _:
            return "edad desconocida"
        
edad = int(input("ingrese la edad de una persona: "))
print(clasificar_edad(edad))