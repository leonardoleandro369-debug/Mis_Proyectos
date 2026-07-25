from datetime import datetime 

def calcular_edad(ano_nacimiento):
    ano_actual = datetime.now().year
    edad = ano_actual - ano_nacimiento
    return edad

ano_nacimiento = int(input("Ingrese el ano de nacimiento: "))
edad = calcular_edad(ano_nacimiento)
print(f"Tienes {edad} de edad")
