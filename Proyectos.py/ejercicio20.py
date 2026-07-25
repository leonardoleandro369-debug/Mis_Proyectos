edad = int(input("ingrese la edad de una persona: "))
if edad < 13:
    print("la persona es un niño")
elif edad >= 13 and edad <= 19: 
    print("la persona es un adolescente")
elif edad >= 20 and edad <= 64:
    print("la persona es un adulto")
elif edad >= 65:
    print("la persona es un anciano")
